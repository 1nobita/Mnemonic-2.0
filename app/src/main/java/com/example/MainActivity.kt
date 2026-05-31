package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.MnemonicAppLayout
import com.example.ui.theme.MnemonicTheme
import com.example.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val viewModel: MainViewModel = viewModel()
      val isDarkThemePref by viewModel.themePreferences.isDarkMode.collectAsState(initial = null)
      val customColorPref by viewModel.themePreferences.customRgbColor.collectAsState(initial = null)

      // Fallback to system setting if no preference is saved
      val isDark = isDarkThemePref ?: isSystemInDarkTheme()

      MnemonicTheme(darkTheme = isDark, customRgb = customColorPref) {
          MnemonicAppLayout(viewModel)
      }
    }
  }
}
