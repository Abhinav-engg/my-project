package com.abhinav.ridanai.screens.story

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

private const val FadedCardAlpha = 0.42f
private const val MidCardAlpha = 0.78f
private const val ProgressFillFraction = 0.56f
private const val LinePrimaryWidthFraction = 0.90f
private const val LineSecondaryWidthFraction = 0.62f
private const val DashLengthPx = 10f
private const val DashGapPx = 10f
private const val PlayTriangleSizeFactor = 0.36f
private const val PauseBarWidthFraction = 0.10f
private const val PauseBarHeightFraction = 0.34f
private const val PauseBarLeftXFraction = 0.37f
private const val PauseBarRightXFraction = 0.53f
private const val PauseBarTopYFraction = 0.33f

@Composable
fun AutoplayLoopIllustration(
    modifier: Modifier = Modifier
) {
    val inkColor = RidanTheme.colors.ink
    val emeraldColor = RidanTheme.colors.emerald
    val cardBorderColor = RidanTheme.colors.ink

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(RidanDimensions.StoryIllustrationHeight),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val centerX = size.width * 0.5f
            val strokePx = RidanDimensions.StrokeMedium.toPx()
            drawLine(
                color = RidanColors.Ink22,
                start = Offset(centerX, RidanDimensions.Space16.toPx()),
                end = Offset(centerX, size.height - RidanDimensions.Space56.toPx()),
                strokeWidth = strokePx,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(DashLengthPx, DashGapPx), 0f),
                cap = StrokeCap.Round
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space14)
        ) {
            Box(
                modifier = Modifier
                    .width(RidanDimensions.IntroCardSampleWidth)
                    .height(RidanDimensions.Space56)
                    .alpha(FadedCardAlpha)
                    .clip(RidanShapeTokens.Card)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, RidanColors.White)
                        )
                    )
                    .border(
                        width = RidanDimensions.StrokeMedium,
                        color = cardBorderColor,
                        shape = RidanShapeTokens.Card
                    )
                    .padding(horizontal = RidanDimensions.Space20),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(RidanDimensions.Space24)
                            .border(
                                width = RidanDimensions.StrokeThin,
                                color = RidanColors.Ink22,
                                shape = RidanShapeTokens.ProgressSegment
                            )
                    )
                    Spacer(modifier = Modifier.width(RidanDimensions.Space14))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(LineSecondaryWidthFraction)
                            .height(RidanDimensions.Space2)
                            .background(RidanColors.Ink22)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .width(RidanDimensions.IntroCardSampleWidth)
                    .height(RidanDimensions.IntroCardSampleHeight)
                    .shadow(
                        elevation = RidanDimensions.ElevationCard,
                        shape = RidanShapeTokens.Card,
                        ambientColor = RidanColors.SoftButter,
                        spotColor = RidanColors.SoftButter
                    )
                    .clip(RidanShapeTokens.Card)
                    .background(RidanColors.White)
                    .border(
                        width = RidanDimensions.StrokeMedium,
                        color = cardBorderColor,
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
                            val trianglePath = Path().apply {
                                val pad = size.width * 0.14f
                                moveTo(pad, pad)
                                lineTo(size.width - pad, size.height * 0.5f)
                                lineTo(pad, size.height - pad)
                                close()
                            }
                            drawPath(path = trianglePath, color = emeraldColor, style = Fill)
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
                                .fillMaxWidth(ProgressFillFraction)
                                .height(RidanDimensions.ProgressSegmentHeight)
                                .clip(RidanShapeTokens.ProgressSegment)
                                .background(RidanTheme.colors.penaltyRed)
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .width(RidanDimensions.IntroCardSampleWidth)
                    .height(RidanDimensions.Space60)
                    .alpha(MidCardAlpha)
                    .clip(RidanShapeTokens.Card)
                    .background(RidanColors.White)
                    .border(
                        width = RidanDimensions.StrokeMedium,
                        color = cardBorderColor,
                        shape = RidanShapeTokens.Card
                    )
                    .padding(horizontal = RidanDimensions.Space20),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Canvas(modifier = Modifier.size(RidanDimensions.Space24)) {
                        val trianglePath = Path().apply {
                            val pad = size.width * PlayTriangleSizeFactor * 0.4f
                            moveTo(pad, pad)
                            lineTo(size.width - pad, size.height * 0.5f)
                            lineTo(pad, size.height - pad)
                            close()
                        }
                        drawPath(path = trianglePath, color = RidanColors.MintSage, style = Fill)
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
            }

            Box(
                modifier = Modifier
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
}
