package com.example.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.viewmodel.MainViewModel

sealed class Screen(val route: String, val title: String, val icon: @Composable () -> Unit) {
    object Aura : Screen("aura", "Aura", { Icon(Icons.Default.Home, contentDescription = "Aura") })
    object Stream : Screen("stream", "Stream", { Icon(Icons.Default.Timeline, contentDescription = "Stream") })
    object Capture : Screen("capture", "Capture", { Icon(Icons.Default.Add, contentDescription = "Capture") })
    object FutureTwin : Screen("futuretwin", "Twin", { Icon(Icons.Default.Chat, contentDescription = "Twin") })
    object Settings : Screen("settings", "Settings", { Icon(Icons.Default.Settings, contentDescription = "Settings") })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MnemonicAppLayout(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                val screens = listOf(Screen.Aura, Screen.Stream, Screen.Capture, Screen.FutureTwin, Screen.Settings)
                screens.forEach { screen ->
                    NavigationBarItem(
                        icon = screen.icon,
                        label = { Text(screen.title) },
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Aura.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Aura.route) { AuraDashboard(viewModel, navController) }
            composable(Screen.Stream.route) { MnemStreamScreen(viewModel) }
            composable(Screen.Capture.route) { CaptureMnemScreen(viewModel, navController) }
            composable(Screen.FutureTwin.route) { FutureTwinChatScreen(viewModel) }
            composable(Screen.Settings.route) { SettingsScreen(viewModel) }
        }
    }
}
