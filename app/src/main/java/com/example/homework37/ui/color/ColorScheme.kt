package com.example.homework37.ui.color

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class ColorScheme(
    val backgroundStart: Color,
    val backgroundEnd: Color,
    val cardBackground: Color,
    val inputBackground: Color,
    val bottomNavBackground: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val iconActive: Color,
    val iconInactive: Color,
    val divider: Color,
    val isLight: Boolean
)

val LocalColorScheme = staticCompositionLocalOf<ColorScheme> {
    darkColors
}