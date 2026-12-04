package com.example.milepad.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val MilepadColorScheme = lightColorScheme(
    primary = MilepadBlue,
    onPrimary = MilepadWhite,
    primaryContainer = MilepadLightBlue,
    onPrimaryContainer = MilepadDarkBlue,
    secondary = MilepadDarkBlue,
    onSecondary = MilepadWhite,
    background = MilepadBackground,
    onBackground = MilepadTextPrimary,
    surface = MilepadWhite,
    onSurface = MilepadTextPrimary,
    surfaceVariant = MilepadBackground,
    onSurfaceVariant = MilepadTextSecondary,
    outline = MilepadBorder,
    error = androidx.compose.ui.graphics.Color(0xFFB91C1C)
)

@Composable
fun MilepadTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MilepadColorScheme,
        typography = Typography,
        content = content
    )
}
