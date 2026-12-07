package com.abhinav.ridanai.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes

object RidanShapeTokens {
    val Pill = CircleShape
    val Button = RoundedCornerShape(RidanDimensions.RadiusButton)
    val Card = RoundedCornerShape(RidanDimensions.RadiusCard)
    val FeatureCard = RoundedCornerShape(RidanDimensions.RadiusSheet)
    val PermissionCard = RoundedCornerShape(RidanDimensions.RadiusLarge)
    val SheetTop = RoundedCornerShape(
        topStart = RidanDimensions.RadiusSheet,
        topEnd = RidanDimensions.RadiusSheet
    )
    val Input = RoundedCornerShape(RidanDimensions.RadiusInput)
    val MultilineInput = RoundedCornerShape(RidanDimensions.RadiusMultilineInput)
    val Chip = RoundedCornerShape(RidanDimensions.RadiusChip)
    val CompactAction = RoundedCornerShape(RidanDimensions.RadiusMedium)
    val SmallPillButton = RoundedCornerShape(RidanDimensions.RadiusPillSmall)
    val SegmentedTrack = RoundedCornerShape(RidanDimensions.RadiusSegmented)
    val SegmentedThumb = RoundedCornerShape(RidanDimensions.RadiusButton)
    val IconBadge = RoundedCornerShape(RidanDimensions.RadiusMedium)
    val LockBadge = RoundedCornerShape(RidanDimensions.RadiusSmall)
    val ProgressSegment = RoundedCornerShape(RidanDimensions.RadiusTiny)
    val ToggleTrack = RoundedCornerShape(RidanDimensions.RadiusPillSmall)
}

val RidanShapes = Shapes(
    extraSmall = RidanShapeTokens.LockBadge,
    small = RidanShapeTokens.IconBadge,
    medium = RidanShapeTokens.PermissionCard,
    large = RidanShapeTokens.Card,
    extraLarge = RidanShapeTokens.SheetTop
)
