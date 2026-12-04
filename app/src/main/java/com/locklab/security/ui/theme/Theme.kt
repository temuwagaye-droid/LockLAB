package com.locklab.security.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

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
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
