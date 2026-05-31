package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.viewmodel.MainViewModel

@Composable
fun SettingsScreen(viewModel: MainViewModel) {
    val isDark by viewModel.themePreferences.isDarkMode.collectAsState(initial = true)
    val customRgb by viewModel.themePreferences.customRgbColor.collectAsState(initial = null)

    var darkState by remember { mutableStateOf(isDark ?: true) }
    
    // Parse current RGB
    var red by remember { mutableStateOf(208f) }
    var green by remember { mutableStateOf(188f) }
    var blue by remember { mutableStateOf(255f) }

    LaunchedEffect(customRgb) {
        if (customRgb != null && customRgb!!.length == 7) {
            try {
                val color = android.graphics.Color.parseColor(customRgb)
                red = android.graphics.Color.red(color).toFloat()
                green = android.graphics.Color.green(color).toFloat()
                blue = android.graphics.Color.blue(color).toFloat()
            } catch (e: Exception) {
                // ignore
            }
        }
    }

    LaunchedEffect(isDark) { darkState = isDark ?: true }

    val currentHex = String.format("#%02X%02X%02X", red.toInt(), green.toInt(), blue.toInt())
    
    val applyChanges = {
        viewModel.setTheme(darkState, currentHex)
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        
        // Preview Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFFD0BCFF), Color(0xFF381E72))
                    ),
                    shape = RoundedCornerShape(28.dp)
                )
                .padding(24.dp)
        ) {
            Column {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                    Column {
                        Text(text = "INTERFACE PREVIEW", color = Color(0xFF1C1B1F).copy(alpha = 0.7f), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        Text(text = "Adaptive UI", color = Color(0xFF1C1B1F), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Medium)
                    }
                    Box(modifier = Modifier.background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(12.dp)).padding(8.dp)) {
                        Icon(Icons.Default.Palette, contentDescription = null, tint = Color(0xFF1C1B1F))
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Box(modifier = Modifier.fillMaxWidth().background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(16.dp)).border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(16.dp)).padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Box(modifier = Modifier.size(32.dp).background(Color(0xFF1C1B1F), CircleShape))
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Box(modifier = Modifier.height(8.dp).width(96.dp).background(Color(0xFF1C1B1F).copy(alpha = 0.4f), CircleShape))
                            Box(modifier = Modifier.height(8.dp).width(64.dp).background(Color(0xFF1C1B1F).copy(alpha = 0.2f), CircleShape))
                        }
                        Box(modifier = Modifier.height(24.dp).width(40.dp).background(Color(0xFF1C1B1F), CircleShape).padding(horizontal = 4.dp), contentAlignment = Alignment.CenterStart) {
                            Box(modifier = Modifier.size(16.dp).background(Color(0xFFD0BCFF), CircleShape))
                        }
                    }
                }
            }
        }

        // Theme Selection
        Column(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(28.dp)).padding(20.dp)) {
            Text(text = "Theme Mode", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(bottom = 16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Light
                Box(
                    modifier = Modifier.weight(1f).background(if (!darkState) MaterialTheme.colorScheme.primary else Color.Transparent, RoundedCornerShape(16.dp))
                        .border(1.dp, if (!darkState) Color.Transparent else MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                        .clickable { 
                            darkState = false 
                            applyChanges()
                        }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.LightMode, contentDescription = "Light", tint = if (!darkState) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "Light", style = MaterialTheme.typography.labelSmall, color = if (!darkState) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                // Dark
                Box(
                    modifier = Modifier.weight(1f).background(if (darkState) MaterialTheme.colorScheme.primary else Color.Transparent, RoundedCornerShape(16.dp))
                        .border(1.dp, if (darkState) Color.Transparent else MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                        .clickable { 
                            darkState = true 
                            applyChanges()
                        }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.DarkMode, contentDescription = "Dark", tint = if (darkState) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "Dark", style = MaterialTheme.typography.labelSmall, color = if (darkState) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        // RGB Customization
        Column(modifier = Modifier.fillMaxWidth().weight(1f).background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(28.dp)).padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = "RGB Color Customization", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                Box(modifier = Modifier.size(24.dp).background(Color(android.graphics.Color.parseColor(currentHex)), CircleShape).border(2.dp, MaterialTheme.colorScheme.outline, CircleShape))
            }
            
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Center) {
                // Red Slider
                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "RED", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.outline)
                    Text(text = red.toInt().toString(), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.outline)
                }
                Slider(value = red, onValueChange = { red = it }, valueRange = 0f..255f, colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color(0xFFEF5350), inactiveTrackColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)))
                
                Spacer(modifier = Modifier.height(8.dp))

                // Green Slider
                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "GREEN", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.outline)
                    Text(text = green.toInt().toString(), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.outline)
                }
                Slider(value = green, onValueChange = { green = it }, valueRange = 0f..255f, colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color(0xFF66BB6A), inactiveTrackColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)))

                Spacer(modifier = Modifier.height(8.dp))

                // Blue Slider
                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "BLUE", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.outline)
                    Text(text = blue.toInt().toString(), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.outline)
                }
                Slider(value = blue, onValueChange = { blue = it }, valueRange = 0f..255f, colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color(0xFF42A5F5), inactiveTrackColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)))
            }

            Button(
                onClick = applyChanges,
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer, contentColor = MaterialTheme.colorScheme.onPrimaryContainer)
            ) {
                Text("Apply Changes", modifier = Modifier.padding(vertical = 8.dp), fontWeight = FontWeight.Medium)
            }
        }
    }
}
