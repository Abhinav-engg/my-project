package com.abhinav.ridanai.screens.story

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import com.abhinav.ridanai.components.RidanCheckIcon
import com.abhinav.ridanai.components.RidanLockIcon
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme
import kotlin.math.roundToInt

private const val OuterLeftRotationDegrees = -14f
private const val InnerLeftRotationDegrees = -7f
private const val InnerRightRotationDegrees = 7f
private const val OuterRightRotationDegrees = 14f
private const val CenterCardStartScale = 0.92f
private const val CenterCardScaleDelta = 0.08f

@Composable
fun WelcomeStackIllustration(
    modifier: Modifier = Modifier
) {
    val inkColor = RidanTheme.colors.ink
    val fanProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        fanProgress.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    val progress = fanProgress.value

    Box(
        modifier = modifier
            .width(RidanDimensions.WelcomeStackWidth)
            .height(RidanDimensions.WelcomeStackHeight),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .alpha(progress.coerceIn(0f, 1f))
        ) {
            val strokePx = RidanDimensions.StrokeMedium.toPx()
            drawLine(
                color = inkColor,
                start = Offset(size.width * 0.84f, size.height * 0.14f),
                end = Offset(size.width * 0.90f, size.height * 0.08f),
                strokeWidth = strokePx,
                cap = StrokeCap.Round
            )
            drawLine(
                color = inkColor,
                start = Offset(size.width * 0.90f, size.height * 0.22f),
                end = Offset(size.width * 0.97f, size.height * 0.19f),
                strokeWidth = strokePx,
                cap = StrokeCap.Round
            )
            drawLine(
                color = inkColor,
                start = Offset(size.width * 0.10f, size.height * 0.80f),
                end = Offset(size.width * 0.04f, size.height * 0.84f),
                strokeWidth = strokePx,
                cap = StrokeCap.Round
            )
            drawLine(
                color = inkColor,
                start = Offset(size.width * 0.15f, size.height * 0.88f),
                end = Offset(size.width * 0.11f, size.height * 0.95f),
                strokeWidth = strokePx,
                cap = StrokeCap.Round
            )
        }

        val cardSlots: List<Triple<Color, Float, Dp>> = listOf(
            Triple(RidanColors.WarmSand, OuterLeftRotationDegrees, -RidanDimensions.Space56),
            Triple(RidanColors.SoftSky, OuterRightRotationDegrees, RidanDimensions.Space56),
            Triple(RidanColors.MintSage, InnerLeftRotationDegrees, -RidanDimensions.Space28),
            Triple(RidanColors.SoftPeach, InnerRightRotationDegrees, RidanDimensions.Space28)
        )

        cardSlots.forEach { (fill, rotation, xOffset) ->
            Box(
                modifier = Modifier
                    .offset { IntOffset((xOffset.toPx() * progress).roundToInt(), 0) }
                    .rotate(rotation * progress)
                    .width(RidanDimensions.WelcomeCardWidth)
                    .height(RidanDimensions.WelcomeCardHeight)
                    .clip(RidanShapeTokens.Card)
                    .background(fill)
                    .border(
                        width = RidanDimensions.StrokeMedium,
                        color = inkColor,
                        shape = RidanShapeTokens.Card
                    )
            )
        }

        Column(
            modifier = Modifier
                .scale(CenterCardStartScale + CenterCardScaleDelta * progress)
                .width(RidanDimensions.WelcomeCardWidth)
                .height(RidanDimensions.WelcomeCardHeight)
                .shadow(
                    elevation = RidanDimensions.ElevationCard,
                    shape = RidanShapeTokens.Card,
                    ambientColor = RidanColors.MintSage,
                    spotColor = RidanColors.MintSage
                )
                .clip(RidanShapeTokens.Card)
                .background(RidanColors.SoftButter)
                .border(
                    width = RidanDimensions.StrokeMedium,
                    color = inkColor,
                    shape = RidanShapeTokens.Card
                )
                .padding(vertical = RidanDimensions.Space16),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(RidanDimensions.WelcomeCenterLockCircleSize)
                    .clip(RidanShapeTokens.Pill)
                    .background(RidanColors.White)
                    .border(
                        width = RidanDimensions.StrokeMedium,
                        color = inkColor,
                        shape = RidanShapeTokens.Pill
                    ),
                contentAlignment = Alignment.Center
            ) {
                RidanLockIcon(
                    color = inkColor,
                    fillColor = RidanColors.Emerald,
                    hasKeyhole = true,
                    size = RidanDimensions.Space40,
                    strokeWidth = RidanDimensions.StrokeMedium
                )
            }
            Spacer(modifier = Modifier.height(RidanDimensions.Space12))
            RidanCheckIcon(
                color = inkColor,
                size = RidanDimensions.Space20,
                strokeWidth = RidanDimensions.StrokeMedium
            )
        }
    }
}
