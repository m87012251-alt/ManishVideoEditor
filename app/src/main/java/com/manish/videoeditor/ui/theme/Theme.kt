package com.manish.videoeditor.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ManishDarkColors = darkColorScheme(
    primary = AccentPrimary,
    onPrimary = BackgroundMain,
    background = BackgroundMain,
    onBackground = TextPrimary,
    surface = BackgroundSecondary,
    onSurface = TextPrimary,
    surfaceVariant = PanelEditing,
    onSurfaceVariant = TextSecondary,
    secondary = StatusSuccess,
    tertiary = StatusWarning
)

@Composable
fun ManishTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ManishDarkColors,
        content = content
    )
}
