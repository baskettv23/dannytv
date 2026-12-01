package com.dannytv.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val Scheme = darkColorScheme(
    primary = Primary, onPrimary = OnPrimary,
    secondary = Secondary, onSecondary = TextPrimary,
    background = Bg, onBackground = TextPrimary,
    surface = Surface, onSurface = TextPrimary,
    surfaceVariant = SurfaceHigh, onSurfaceVariant = TextMuted,
    error = Danger
)

@Composable
fun DannyTvTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, typography = DannyTypography, content = content)
}
