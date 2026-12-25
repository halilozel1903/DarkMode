package com.halil.ozel.darkmode

import android.graphics.Color.TRANSPARENT
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
            themeMode?.let { mode ->
                val dark = mode.isDark(isSystemInDarkTheme())
                // The icons of the system bars follow the theme of the app and not the one of the phone.
                LaunchedEffect(dark) {
                    val style = SystemBarStyle.auto(TRANSPARENT, TRANSPARENT) { dark }
                    enableEdgeToEdge(style, style)
                }
                DarkModeTheme(dark) {
                    HomeScreen(mode, onSelect = viewModel::select)
                }
            }
        }
    }
}
