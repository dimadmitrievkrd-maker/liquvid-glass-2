package com.example.lumaglass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lumaglass.ui.GlassHomeScreen
import com.example.lumaglass.ui.GlassViewModel
import com.example.lumaglass.ui.theme.LumaGlassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val model: GlassViewModel = viewModel()
            val systemDark = isSystemInDarkTheme()
            val darkTheme = model.darkTheme ?: systemDark
            LaunchedEffect(darkTheme) {
                window.statusBarColor = Color.Transparent.toArgb()
                window.navigationBarColor = Color.Transparent.toArgb()
                @Suppress("DEPRECATION")
                window.decorView.systemUiVisibility = if (darkTheme) 0 else
                    android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
                        android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
            }
            LumaGlassTheme(darkTheme = darkTheme) {
                GlassHomeScreen(model, darkTheme = darkTheme)
            }
        }
    }
}
