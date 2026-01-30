package com.example.homework37.ui.color

import androidx.compose.ui.graphics.Color

object ColorPalette {

    object BackgroundColors {
        val DarkGradientTop = Color(0xFF22343C)
        val DarkGradientBottom = Color(0xFF1F2E35)

        val LightGradientTop = Color(0xFFF5F5F5)
        val LightGradientBottom = Color(0xFFE0E0E0)
    }

    object ShadowColors {
        val MaskStart = Color(0x001A3B34)
        val MaskEnd = Color(0xB30B0B0B)

        val CardShadow = Color(0xFF19282F)
    }

    object SurfaceColors {
        val DarkCardBackground = Color(0xFF30444E)
        val DarkInputBackground = Color(0xff2A3C44)

        val DarkBottomNavBackground = Color(0xFF30444E)

        val LightCardBackground = Color(0xFFFFFFFF)
        val LightInputBackground = Color(0xFFF0F0F0)

        val LightBottomNavBackground = Color(0xFFFFFFFF)
    }

    object ContentColors {
        val DarkTextPrimary = Color(0xFFFFFFFF)
        val DarkTextSecondary = Color(0xFF96A7AF)

        val IconActive = Color(0xFF3DD598)
        val IconInactiveDark = Color(0xFF96A7AF)

        val LightTextPrimary = Color(0xFF000000)
        val LightTextSecondary = Color(0xFF757575)

        val IconInactiveLight = Color(0xFFBDBDBD)
    }

    object OutlineColors {
        val DividerDark = Color(0xFFB8C2C0)
        val DividerLight = Color(0xFFE0E0E0)
    }
}