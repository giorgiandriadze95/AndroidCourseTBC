package com.example.tbcvisitor.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.tbcvisitor.R

val BpgNinoMtavruli = FontFamily(

    Font(R.font.bpg_nino_mtavruli_normal, FontWeight.Normal),

    Font(R.font.bpg_nino_mtavruli_bold, FontWeight.Bold)
)


val DmSerif = FontFamily(
    Font(R.font.dm_serif_text_regular, FontWeight.Normal)
)


val Typography = Typography(

    headlineLarge = TextStyle(
        fontFamily = BpgNinoMtavruli,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = BpgNinoMtavruli,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),

    labelLarge = TextStyle(
        fontFamily = BpgNinoMtavruli,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    )
)
