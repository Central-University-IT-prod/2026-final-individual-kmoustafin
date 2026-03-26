package com.teils.core.uikit.presentation.theme.configs

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal val LightColorScheme = lightColorScheme(
    background = Color(0xFFE7E7E7),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFF5F5F5),
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
    onSurfaceVariant = Color(0xFF707070),
    primary = Color(0xFF5E73FF),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF4B87FF),
    onSecondary = Color(0xFFFFFFFF),
    error = Color(0xFFFF5757),
)

internal val DarkColorScheme = darkColorScheme(
    background = Color(0xFF000000),
    surface = Color(0xFF131313),
    surfaceVariant = Color(0xFF282828),
    onBackground = Color(0xFFFFFFFF),
    onSurface = Color(0xFFFFFFFF),
    onSurfaceVariant = Color(0xFF868686),
    primary = Color(0xFF5E73FF),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF4B87FF),
    onSecondary = Color(0xFFFFFFFF),
    error = Color(0xFFFF5757),
)