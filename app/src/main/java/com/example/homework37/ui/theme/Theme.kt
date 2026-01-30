package com.example.homework37.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.homework37.ui.color.ColorScheme
import com.example.homework37.ui.color.LocalColorScheme
import com.example.homework37.ui.color.darkColors
import com.example.homework37.ui.color.lightColors
import com.example.homework37.ui.typography.ColorSchemeTypography
import com.example.homework37.ui.typography.LocalColorSchemeTypography

@Composable
fun appTheme(
    isDark: Boolean,
    content: @Composable () -> Unit
) {
    val colors = if (isDark) darkColors else lightColors

    CompositionLocalProvider(
        LocalColorScheme provides colors
    ) {
        content()
    }
}

object AppTheme {
    val colors: ColorScheme
        @Composable
        get() = LocalColorScheme.current

    val typography: ColorSchemeTypography
        @Composable
        get() = LocalColorSchemeTypography.current
}