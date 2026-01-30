package com.example.homework37.ui.typography

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.homework37.R

@Immutable
data class ColorSchemeTypography(
    val titleLarge: TextStyle,
    val titleMedium: TextStyle,
    val bodyMain: TextStyle,
    val labelSecondary: TextStyle
)

val SFProDisplay = FontFamily(
    Font(R.font.sf_pro_regular)
)

val AppTypography = ColorSchemeTypography(
    titleLarge = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 20.sp,
        fontFamily = SFProDisplay
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = SFProDisplay
    ),
    bodyMain = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 22.sp,
        fontFamily = SFProDisplay
    ),
    labelSecondary = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        fontFamily = SFProDisplay
    )
)

val LocalColorSchemeTypography = staticCompositionLocalOf<ColorSchemeTypography> {
    AppTypography
}