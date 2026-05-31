package com.example.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.viewmodel.MainViewModel

@Composable
fun CaptureMnemScreen(viewModel: MainViewModel, navController: NavController) {
    var title by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var selectedMood by remember { mutableStateOf("Calm") }
    val moods = listOf("Calm", "Anxious", "Proud", "Motivated", "Regretful", "Grateful")

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Capture Mnem", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Experience Title") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Primary Emotion", style = MaterialTheme.typography.titleSmall)
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            // Very simple row for first 3
            moods.take(3).forEach { mood ->
                FilterChip(
                    selected = selectedMood == mood,
                    onClick = { selectedMood = mood },
                    label = { Text(mood) }
                )
            }
        }
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            moods.drop(3).forEach { mood ->
                FilterChip(
                    selected = selectedMood == mood,
                    onClick = { selectedMood = mood },
                    label = { Text(mood) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("What did you see, hear, or feel?") },
            modifier = Modifier.fillMaxWidth().weight(1f),
            maxLines = 10
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (title.isNotBlank()) {
                    viewModel.saveMnem(title, selectedMood, notes)
                    navController.navigate("stream") { popUpTo("capture") { inclusive = true } }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save into Vault")
        }
    }
}
