package com.example.simplecontactapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Dark Mode
private val DarkColorScheme = darkColorScheme(
    primary = Green,
    primaryContainer = DarkGreen,
    secondary = LightGreen,
    background = BackgroundDark,
    surface = SurfaceDark,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = TextOnDark,
    onSurface = TextOnDark,
    onPrimaryContainer = Color.White
)

// Light Mode
private val LightColorScheme = lightColorScheme(
    primary = Green,
    primaryContainer = LightGreen,
    secondary = DarkGreen,
    background = BackgroundLight,
    surface = SurfaceLight,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = TextOnLight,
    onSurface = TextOnLight,
    onPrimaryContainer = Color.Black
)

@Composable
fun SimpleContactAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
