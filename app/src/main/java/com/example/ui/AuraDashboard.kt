package com.example.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.viewmodel.MainViewModel

@Composable
fun AuraDashboard(viewModel: MainViewModel, navController: NavController) {
    val suggestions by viewModel.auraSuggestions.collectAsState()
    val mnems by viewModel.mnems.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Aura Co-Pilot", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(text = "Now", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(8.dp))
        
        suggestions.forEach { suggestion ->
            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                PaddingValues(16.dp)
                Text(text = suggestion, modifier = Modifier.padding(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Recent Memories", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(8.dp))
        
        if (mnems.isEmpty()) {
            Text(text = "No memories captured yet.")
        } else {
            mnems.take(3).forEach { mnem ->
                Card(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = mnem.title, fontWeight = FontWeight.Bold)
                        Text(text = "Mood: ${mnem.mood}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
