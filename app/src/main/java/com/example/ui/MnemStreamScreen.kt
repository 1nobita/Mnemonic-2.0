package com.example.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.viewmodel.MainViewModel

@Composable
fun MnemStreamScreen(viewModel: MainViewModel) {
    val mnems by viewModel.mnems.collectAsState()
    var showForge by remember { mutableStateOf(false) }

    if (showForge) {
        AlertDialog(
            onDismissRequest = { showForge = false },
            title = { Text("Memory Forge") },
            text = { Text("Welcome to the Forge. Select past memories to combine them into a custom emotional synthetic Dreamscape. (Simulation feature enabled)") },
            confirmButton = {
                TextButton(onClick = { showForge = false }) { Text("Close") }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = "Memory Stream", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Button(onClick = { showForge = true }) {
                Text("Forge")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        if (mnems.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "The stream is empty. Add a memory.")
            }
        } else {
            LazyColumn {
                items(mnems) { mnem ->
                    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = mnem.title, fontWeight = FontWeight.Bold)
                                Text(text = "Mood: ${mnem.mood}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = mnem.notes, style = MaterialTheme.typography.bodyMedium)
                            }
                            IconButton(onClick = { viewModel.deleteMnem(mnem.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete Memory")
                            }
                        }
                    }
                }
            }
        }
    }
}

