package com.locklab.security.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val NavyDeep = Color(0xFF0A1929)
val Charcoal = Color(0xFF1D2939)
val ElectricBlue = Color(0xFF007AFF)
val PurpleAccent = Color(0xFF8A2BE2)
val White = Color(0xFFFFFFFF)

private val DarkColors = darkColorScheme(
    primary = ElectricBlue,
    secondary = PurpleAccent,
    background = NavyDeep,
    surface = Charcoal,
    onBackground = White,
    onSurface = White
)

private val LightColors = lightColorScheme(
    primary = ElectricBlue,
    secondary = PurpleAccent,
    background = White,
    surface = White,
    onBackground = NavyDeep,
    onSurface = NavyDeep
)

@Composable
fun LockLabTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
