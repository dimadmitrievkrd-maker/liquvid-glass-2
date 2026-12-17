package com.example.lumaglass.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF5454B8), onPrimary = Color.White,
    secondary = Color(0xFF5D708F), background = Color(0xFFF1F3FA),
    surface = Color(0xFFF8F9FE), onSurface = Color(0xFF202235),
    surfaceVariant = Color(0xFFE7E9F2), onSurfaceVariant = Color(0xFF636579)
)
private val DarkColors = darkColorScheme(
    primary = Color(0xFFB7B5FF), onPrimary = Color(0xFF24245E),
    secondary = Color(0xFFB5C7E6), background = Color(0xFF11121B),
    surface = Color(0xFF1A1B27), onSurface = Color(0xFFF0F0FA),
    surfaceVariant = Color(0xFF292A39), onSurfaceVariant = Color(0xFFB7B8CB)
)

@Composable
fun LumaGlassTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors, content = content)
}
