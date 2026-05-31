package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "theme_prefs")

class ThemePreferences(private val context: Context) {
    companion object {
        val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
        val CUSTOM_RGB_COLOR = stringPreferencesKey("custom_rgb_color")
    }

    val isDarkMode: Flow<Boolean?> = context.dataStore.data.map { preferences ->
        preferences[IS_DARK_MODE]
    }

    val customRgbColor: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[CUSTOM_RGB_COLOR]
    }

    suspend fun saveThemeConfig(isDark: Boolean, colorHex: String) {
        context.dataStore.edit { prefs ->
            prefs[IS_DARK_MODE] = isDark
            prefs[CUSTOM_RGB_COLOR] = colorHex
        }
    }
}
