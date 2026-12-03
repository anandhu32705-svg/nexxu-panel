package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val NexxuDarkColors = darkColorScheme(
    primary = NeonCyan,
    secondary = NeonPurple,
    background = DarkBackground,
    surface = DarkSurface
)

@Composable
fun NexxuPanelTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NexxuDarkColors,
        content = content
    )
}
