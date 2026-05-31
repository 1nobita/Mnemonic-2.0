package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.MnemonicApplication
import com.example.api.Content
import com.example.api.GenerateContentRequest
import com.example.api.Part
import com.example.api.RetrofitClient
import com.example.data.ContextState
import com.example.data.Mnem
import com.example.data.ThemePreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as MnemonicApplication).repository
    val themePreferences = ThemePreferences(application)

    val mnems: StateFlow<List<Mnem>> = repository.allMnems.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // FutureTwin Chat State
    private val _chatMessages = MutableStateFlow<List<Pair<String, String>>>(emptyList())
    val chatMessages: StateFlow<List<Pair<String, String>>> = _chatMessages
    private val _isTwinThinking = MutableStateFlow(false)
    val isTwinThinking: StateFlow<Boolean> = _isTwinThinking

    // Aura Suggestions (simulated locally)
    private val _auraSuggestions = MutableStateFlow<List<String>>(
        listOf("You usually study at 9 PM. Start focus mode?", "Long scrolling detected. Need sleep?")
    )
    val auraSuggestions: StateFlow<List<String>> = _auraSuggestions

    fun saveMnem(title: String, mood: String, notes: String) {
        viewModelScope.launch {
            repository.insertMnem(Mnem(title = title, mood = mood, notes = notes))
        }
    }

    fun deleteMnem(id: Int) {
        viewModelScope.launch {
            repository.deleteMnem(id)
        }
    }

    fun setTheme(isDark: Boolean, rgbHex: String) {
        viewModelScope.launch {
            themePreferences.saveThemeConfig(isDark, rgbHex)
        }
    }

    fun askFutureTwin(question: String, apiKey: String) {
        viewModelScope.launch {
            _chatMessages.update { it + Pair("User", question) }
            _isTwinThinking.value = true

            // Gather context from past Memories
            val contextMemories = mnems.value.take(5).joinToString("; ") { "${it.title} (Mood: ${it.mood})" }
            val prompt = """
                You are FutureTwin, an AI life simulator. Based on the user's past memories: [$contextMemories], 
                answer this question about their future or life choices: "$question".
                Be direct, insightful, and offer a prediction or recommendation.
            """.trimIndent()

            val request = GenerateContentRequest(
                contents = listOf(Content(parts = listOf(Part(text = prompt))))
            )

            try {
                val response = RetrofitClient.service.generateContent(apiKey, request)
                val reply = response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: "I cannot see the future right now."
                _chatMessages.update { it + Pair("FutureTwin", reply) }
            } catch (e: Exception) {
                _chatMessages.update { it + Pair("FutureTwin", "Error connecting to simulator: \${e.message}") }
            } finally {
                _isTwinThinking.value = false
            }
        }
    }
}
