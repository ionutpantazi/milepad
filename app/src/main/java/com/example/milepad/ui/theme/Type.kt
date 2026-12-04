@file:OptIn(androidx.compose.ui.text.ExperimentalTextApi::class)

package com.example.milepad.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontSynthesis
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.example.milepad.R

private val Inter = FontFamily(
    Font(
        R.font.inter,
        weight = FontWeight.Normal,
        variationSettings = FontVariation.Settings(FontVariation.weight(400))
    ),
    Font(
        R.font.inter,
        weight = FontWeight.SemiBold,
        variationSettings = FontVariation.Settings(FontVariation.weight(600))
    ),
    Font(
        R.font.inter,
        weight = FontWeight.Bold,
        variationSettings = FontVariation.Settings(FontVariation.weight(700))
    )
)

private fun textStyle(size: Int, lineHeight: Int, weight: FontWeight) = TextStyle(
    fontFamily = Inter,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    fontSynthesis = FontSynthesis.None
)

val Typography = Typography(
    displayLarge = textStyle(57, 64, FontWeight.Bold),
    displayMedium = textStyle(45, 52, FontWeight.Bold),
    displaySmall = textStyle(36, 44, FontWeight.Bold),
    headlineLarge = textStyle(32, 40, FontWeight.Bold),
    headlineMedium = textStyle(28, 36, FontWeight.Bold),
    headlineSmall = textStyle(24, 32, FontWeight.Bold),
    titleLarge = textStyle(22, 28, FontWeight.SemiBold),
    titleMedium = textStyle(16, 24, FontWeight.SemiBold),
    titleSmall = textStyle(14, 20, FontWeight.SemiBold),
    bodyLarge = textStyle(16, 24, FontWeight.Normal),
    bodyMedium = textStyle(14, 20, FontWeight.Normal),
    bodySmall = textStyle(12, 16, FontWeight.Normal),
    labelLarge = textStyle(14, 20, FontWeight.SemiBold),
    labelMedium = textStyle(12, 16, FontWeight.SemiBold),
    labelSmall = textStyle(11, 16, FontWeight.SemiBold)
)
