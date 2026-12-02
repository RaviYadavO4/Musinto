// File: MainActivity.kt
package com.dev.musinto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.dev.musinto.data.MusintoPreferences
import com.dev.musinto.ui.theme.MusintoTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val systemDark = isSystemInDarkTheme()
            val prefs = remember { MusintoPreferences(applicationContext) }
            val savedDarkMode by prefs.isDarkModeFlow.collectAsState(initial = null)
            val coroutineScope = rememberCoroutineScope()

            val isDarkTheme = savedDarkMode ?: systemDark

            MusintoTheme(darkTheme = isDarkTheme) {
                MusintoApp(
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = { enabled ->
                        coroutineScope.launch {
                            prefs.setDarkMode(enabled)
                        }
                    }
                )
            }
        }
    }
}
