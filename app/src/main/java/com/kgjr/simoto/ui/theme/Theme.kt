package com.kgjr.simoto.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ColorScheme = lightColorScheme(
    primary            = Primary,
    onPrimary          = OnPrimary,
    primaryContainer   = PrimaryContainer,
    onPrimaryContainer = OnPrimaryDark,

    secondary            = Secondary,
    onSecondary          = OnSecondary,
    secondaryContainer   = SecondaryContainer,
    onSecondaryContainer = OnSecondaryDark,

    tertiary            = AccentSuccess,
    onTertiary          = OnAccentSuccess,
    tertiaryContainer   = AccentSuccessContainer,
    onTertiaryContainer = AccentSuccess,

    background       = BackgroundPage,
    onBackground     = TextPrimary,
    surface          = BackgroundSurface,
    onSurface        = TextPrimary,
    surfaceVariant   = BorderSubtle,
    onSurfaceVariant = TextSecondary,

    error   = SemanticError,
    onError = White,
    outline = BorderDefault,
)

@Composable
fun SiMotoTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = Typography,
        content = content
    )
}