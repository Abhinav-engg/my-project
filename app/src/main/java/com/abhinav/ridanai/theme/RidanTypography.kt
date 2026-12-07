package com.abhinav.ridanai.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

private const val TabularNumerals = "tnum"

object RidanTextStyles {
    val Display = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = RidanDimensions.FontSizeDisplay,
        lineHeight = RidanDimensions.LineHeightDisplay,
        letterSpacing = RidanDimensions.LetterSpacingDisplay
    )

    val Headline = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = RidanDimensions.FontSizeHeadline,
        lineHeight = RidanDimensions.LineHeightHeadline,
        letterSpacing = RidanDimensions.LetterSpacingHeadline
    )

    val Metric = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = RidanDimensions.FontSizeMetric,
        lineHeight = RidanDimensions.LineHeightMetric,
        letterSpacing = RidanDimensions.LetterSpacingMetric,
        fontFeatureSettings = TabularNumerals
    )

    val SheetTitle = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = RidanDimensions.FontSizeTitleLarge,
        lineHeight = RidanDimensions.LineHeightTitleLarge,
        letterSpacing = RidanDimensions.LetterSpacingTitleLarge
    )

    val CardTitle = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = RidanDimensions.FontSizeTitleMedium,
        lineHeight = RidanDimensions.LineHeightTitleMedium,
        letterSpacing = RidanDimensions.LetterSpacingTitleMedium
    )

    val BrandWordmark = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = RidanDimensions.FontSizeTitleMedium,
        lineHeight = RidanDimensions.LineHeightTitleMedium,
        letterSpacing = RidanDimensions.LetterSpacingTitleMedium
    )

    val BodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = RidanDimensions.FontSizeBodyLarge,
        lineHeight = RidanDimensions.LineHeightBodyLarge,
        letterSpacing = RidanDimensions.LetterSpacingBodyLarge
    )

    val BodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = RidanDimensions.FontSizeBodyMedium,
        lineHeight = RidanDimensions.LineHeightBodyMedium,
        letterSpacing = RidanDimensions.LetterSpacingBodyMedium
    )

    val BodySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = RidanDimensions.FontSizeBodySmall,
        lineHeight = RidanDimensions.LineHeightBodySmall,
        letterSpacing = RidanDimensions.LetterSpacingBodySmall
    )

    val ButtonLabel = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = RidanDimensions.FontSizeLabelLarge,
        lineHeight = RidanDimensions.LineHeightLabelLarge,
        letterSpacing = RidanDimensions.LetterSpacingLabelLarge
    )

    val LabelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = RidanDimensions.FontSizeLabelMedium,
        lineHeight = RidanDimensions.LineHeightLabelMedium,
        letterSpacing = RidanDimensions.LetterSpacingLabelMedium
    )

    val MicroLabel = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = RidanDimensions.FontSizeLabelSmall,
        lineHeight = RidanDimensions.LineHeightLabelSmall,
        letterSpacing = RidanDimensions.LetterSpacingLabelSmall
    )

    val StepCounter = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Medium,
        fontSize = RidanDimensions.FontSizeStepCounter,
        lineHeight = RidanDimensions.LineHeightStepCounter,
        letterSpacing = RidanDimensions.LetterSpacingStepCounter,
        fontFeatureSettings = TabularNumerals
    )

    val AppInitials = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = RidanDimensions.FontSizeBodySmall,
        lineHeight = RidanDimensions.LineHeightBodySmall,
        letterSpacing = RidanDimensions.LetterSpacingLabelSmall
    )
}

val RidanTypography = Typography(
    displaySmall = RidanTextStyles.Display,
    headlineLarge = RidanTextStyles.Headline,
    headlineMedium = RidanTextStyles.Metric,
    headlineSmall = RidanTextStyles.SheetTitle,
    titleLarge = RidanTextStyles.SheetTitle,
    titleMedium = RidanTextStyles.CardTitle,
    titleSmall = RidanTextStyles.LabelMedium,
    bodyLarge = RidanTextStyles.BodyLarge,
    bodyMedium = RidanTextStyles.BodyMedium,
    bodySmall = RidanTextStyles.BodySmall,
    labelLarge = RidanTextStyles.ButtonLabel,
    labelMedium = RidanTextStyles.LabelMedium,
    labelSmall = RidanTextStyles.MicroLabel
)
