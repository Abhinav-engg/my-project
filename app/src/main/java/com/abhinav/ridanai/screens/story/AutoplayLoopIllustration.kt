package com.abhinav.ridanai.screens.story

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.IntOffset
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme
import kotlin.math.roundToInt

private const val CycleDurationMillis = 2200
private const val PlayPhaseEndFraction = 0.66f
private const val PausePulseDurationMillis = 1100
private const val PauseScaleMin = 0.96f
private const val PauseScaleMax = 1.04f
private const val TopFadeStop = 0.22f
private const val BottomFadeStart = 0.78f
private const val TopSlotAlpha = 0.42f
private const val CenterSlotAlpha = 1f
private const val BottomSlotAlpha = 0.72f
private const val ZeroAlpha = 0f
private const val SlotTopIndex = -1
private const val SlotCenterIndex = 0
private const val SlotBottomIndex = 1
private const val SlotIncomingIndex = 2
private const val DashLengthPx = 10f
private const val DashGapPx = 10f
private const val LinePrimaryWidthFraction = 0.90f
private const val LineSecondaryWidthFraction = 0.62f
private const val PlayTriangleInsetFraction = 0.14f
private const val PauseBarWidthFraction = 0.10f
private const val PauseBarHeightFraction = 0.34f
private const val PauseBarLeftXFraction = 0.37f
private const val PauseBarRightXFraction = 0.53f
private const val PauseBarTopYFraction = 0.33f
private const val AnimationLabelCycle = "autoplayCycle"
private const val AnimationLabelPause = "pausePulse"

@Composable
fun AutoplayLoopIllustration(
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = AnimationLabelCycle)
    val cycleProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = CycleDurationMillis,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = AnimationLabelCycle
    )

    val pauseScale by infiniteTransition.animateFloat(
        initialValue = PauseScaleMin,
        targetValue = PauseScaleMax,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = PausePulseDurationMillis,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = AnimationLabelPause
    )

    val scrollFraction = if (cycleProgress <= PlayPhaseEndFraction) {
        0f
    } else {
        val rawScroll = (cycleProgress - PlayPhaseEndFraction) / (1f - PlayPhaseEndFraction)
        FastOutSlowInEasing.transform(rawScroll.coerceIn(0f, 1f))
    }

    val activeFillProgress = (cycleProgress / PlayPhaseEndFraction).coerceIn(0f, 1f)
    val inkColor = RidanTheme.colors.ink
    val emeraldColor = RidanTheme.colors.emerald
    val slots = listOf(SlotTopIndex, SlotCenterIndex, SlotBottomIndex, SlotIncomingIndex)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(RidanDimensions.StoryIllustrationHeight),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(RidanDimensions.AutoplayViewportHeight)
                .clipToBounds()
                .graphicsLayer {
                    compositingStrategy = CompositingStrategy.Offscreen
                }
                .drawWithContent {
                    drawContent()
                    drawRect(
                        brush = Brush.verticalGradient(
                            0f to Color.Transparent,
                            TopFadeStop to Color.Black,
                            BottomFadeStart to Color.Black,
                            1f to Color.Transparent
                        ),
                        blendMode = BlendMode.DstIn
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val centerX = size.width * 0.5f
                drawLine(
                    color = RidanColors.Ink22,
                    start = Offset(centerX, 0f),
                    end = Offset(centerX, size.height),
                    strokeWidth = RidanDimensions.StrokeMedium.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(DashLengthPx, DashGapPx), 0f),
                    cap = StrokeCap.Round
                )
            }

            slots.forEach { slotIndex ->
                val relativePosition = slotIndex - scrollFraction
                val cardAlpha = when {
                    relativePosition <= -1f ->
                        ((relativePosition + 2f).coerceIn(0f, 1f)) * TopSlotAlpha
                    relativePosition <= 0f ->
                        TopSlotAlpha + (CenterSlotAlpha - TopSlotAlpha) * (relativePosition + 1f)
                    relativePosition <= 1f ->
                        CenterSlotAlpha - (CenterSlotAlpha - BottomSlotAlpha) * relativePosition
                    else ->
                        ((2f - relativePosition).coerceIn(0f, 1f)) * BottomSlotAlpha
                }.coerceIn(ZeroAlpha, CenterSlotAlpha)

                val centerFocus = (1f - kotlin.math.abs(relativePosition)).coerceIn(0f, 1f)
                val triangleColor = lerp(RidanColors.MintSage, emeraldColor, centerFocus)
                val cardBarProgress = when (slotIndex) {
                    SlotTopIndex -> 1f
                    SlotCenterIndex -> activeFillProgress
                    else -> 0f
                }

                Box(
                    modifier = Modifier
                        .offset {
                            IntOffset(
                                x = 0,
                                y = (relativePosition * RidanDimensions.AutoplayCardPitch.toPx()).roundToInt()
                            )
                        }
                        .width(RidanDimensions.IntroCardSampleWidth)
                        .height(RidanDimensions.AutoplayCardHeight)
                        .alpha(cardAlpha)
                        .shadow(
                            elevation = RidanDimensions.ElevationCard * centerFocus,
                            shape = RidanShapeTokens.Card,
                            ambientColor = RidanColors.SoftButter,
                            spotColor = RidanColors.SoftButter
                        )
                        .clip(RidanShapeTokens.Card)
                        .background(RidanColors.White)
                        .border(
                            width = RidanDimensions.StrokeMedium,
                            color = inkColor,
                            shape = RidanShapeTokens.Card
                        )
                        .padding(
                            horizontal = RidanDimensions.Space20,
                            vertical = RidanDimensions.Space14
                        )
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Canvas(modifier = Modifier.size(RidanDimensions.Space28)) {
                                val pad = size.width * PlayTriangleInsetFraction
                                val trianglePath = Path().apply {
                                    moveTo(pad, pad)
                                    lineTo(size.width - pad, size.height * 0.5f)
                                    lineTo(pad, size.height - pad)
                                    close()
                                }
                                drawPath(path = trianglePath, color = triangleColor, style = Fill)
                                drawPath(
                                    path = trianglePath,
                                    color = inkColor,
                                    style = Stroke(
                                        width = RidanDimensions.StrokeMedium.toPx(),
                                        cap = StrokeCap.Round,
                                        join = StrokeJoin.Round
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.width(RidanDimensions.Space14))
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space8)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(LinePrimaryWidthFraction)
                                        .height(RidanDimensions.Space2)
                                        .background(inkColor)
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(LineSecondaryWidthFraction)
                                        .height(RidanDimensions.Space2)
                                        .background(inkColor)
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(RidanDimensions.ProgressSegmentHeight)
                                .clip(RidanShapeTokens.ProgressSegment)
                                .background(RidanColors.Ink12)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(cardBarProgress)
                                    .height(RidanDimensions.ProgressSegmentHeight)
                                    .clip(RidanShapeTokens.ProgressSegment)
                                    .background(RidanTheme.colors.penaltyRed)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(RidanDimensions.Space16))

        Box(
            modifier = Modifier
                .scale(pauseScale)
                .size(RidanDimensions.PauseBadgeSize)
                .clip(RidanShapeTokens.Pill)
                .background(RidanColors.White)
                .border(
                    width = RidanDimensions.StrokeMedium,
                    color = emeraldColor,
                    shape = RidanShapeTokens.Pill
                ),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val barWidth = size.width * PauseBarWidthFraction
                val barHeight = size.height * PauseBarHeightFraction
                val barTop = size.height * PauseBarTopYFraction
                val radius = CornerRadius(barWidth * 0.5f, barWidth * 0.5f)
                drawRoundRect(
                    color = emeraldColor,
                    topLeft = Offset(size.width * PauseBarLeftXFraction, barTop),
                    size = Size(barWidth, barHeight),
                    cornerRadius = radius
                )
                drawRoundRect(
                    color = emeraldColor,
                    topLeft = Offset(size.width * PauseBarRightXFraction, barTop),
                    size = Size(barWidth, barHeight),
                    cornerRadius = radius
                )
            }
        }
    }
}
