package com.tzukasaf.lostfound.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.tzukasaf.lostfound.R

// Assistant has Latin and Hebrew letters, so both languages look the same. One file holds every weight.
@OptIn(ExperimentalTextApi::class)
private fun assistant(weight: FontWeight) =
    Font(R.font.assistant, weight, variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight)))

private val Assistant = FontFamily(
    assistant(FontWeight.Normal),
    assistant(FontWeight.SemiBold),
    assistant(FontWeight.Bold),
)

private val Default = Typography()

private fun TextStyle.inAssistant(weight: FontWeight) = copy(fontFamily = Assistant, fontWeight = weight)

/** Material's sizes in the Assistant typeface. */
val AppTypography = Typography(
    headlineMedium = Default.headlineMedium.inAssistant(FontWeight.Bold),
    headlineSmall = Default.headlineSmall.inAssistant(FontWeight.Bold),
    titleLarge = Default.titleLarge.inAssistant(FontWeight.Bold),
    titleMedium = Default.titleMedium.inAssistant(FontWeight.SemiBold),
    bodyLarge = Default.bodyLarge.inAssistant(FontWeight.Normal),
    bodyMedium = Default.bodyMedium.inAssistant(FontWeight.Normal),
    bodySmall = Default.bodySmall.inAssistant(FontWeight.Normal),
    labelLarge = Default.labelLarge.inAssistant(FontWeight.SemiBold),
    labelMedium = Default.labelMedium.inAssistant(FontWeight.SemiBold),
)
