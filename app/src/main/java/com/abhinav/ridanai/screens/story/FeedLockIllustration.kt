package com.abhinav.ridanai.screens.story

import androidx.compose.animation.core.FastOutSlowInEasing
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.IntOffset
import com.abhinav.ridanai.components.RidanLockIcon
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme
import kotlin.math.roundToInt

private const val PhoneLinePrimaryFraction = 0.72f
private const val PhoneLineSecondaryFraction = 0.48f
private const val TriangleTopFraction = 0.34f
private const val TriangleBottomFraction = 0.56f
private const val TriangleLeftFraction = 0.38f
private const val TriangleRightFraction = 0.64f
private const val FloatDurationMillis = 1600
private const val LockPulseDurationMillis = 1200
private const val LockScaleMin = 0.96f
private const val LockScaleMax = 1.05f
private const val AnimationLabelFeedLock = "feedLockMotion"

@Composable
fun FeedLockIllustration(
    modifier: Modifier = Modifier
) {
    val inkColor = RidanTheme.colors.ink
    val emeraldColor = RidanColors.Emerald
    val infiniteTransition = rememberInfiniteTransition(label = AnimationLabelFeedLock)

    val floatProgress by infiniteTransition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = FloatDurationMillis, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = AnimationLabelFeedLock
    )

    val lockScale by infiniteTransition.animateFloat(
        initialValue = LockScaleMin,
        targetValue = LockScaleMax,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = LockPulseDurationMillis, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = AnimationLabelFeedLock
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(RidanDimensions.StoryIllustrationHeight),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(RidanDimensions.Space36)
        ) {
            Box(
                modifier = Modifier
                    .width(RidanDimensions.IntroPhoneOutlineWidth)
                    .height(RidanDimensions.IntroPhoneOutlineHeight)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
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
                            color = inkColor,
                            shape = RidanShapeTokens.Card
                        )
                        .padding(RidanDimensions.Space20)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val playPath = Path().apply {
                            moveTo(size.width * TriangleLeftFraction, size.height * TriangleTopFraction)
                            lineTo(
                                size.width * TriangleRightFraction,
                                size.height * (TriangleTopFraction + TriangleBottomFraction) * 0.5f
                            )
                            lineTo(size.width * TriangleLeftFraction, size.height * TriangleBottomFraction)
                            close()
                        }
                        drawPath(path = playPath, color = emeraldColor, style = Fill)
                        drawPath(
                            path = playPath,
                            color = inkColor,
                            style = Stroke(
                                width = RidanDimensions.StrokeMedium.toPx(),
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space10)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(PhoneLinePrimaryFraction)
                                .height(RidanDimensions.Space2)
                                .background(inkColor)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(PhoneLineSecondaryFraction)
                                .height(RidanDimensions.Space2)
                                .background(inkColor)
                        )
                    }
                }

                RidanLockIcon(
                    color = inkColor,
                    fillColor = emeraldColor,
                    hasKeyhole = true,
                    size = RidanDimensions.Space56,
                    strokeWidth = RidanDimensions.StrokeMedium,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = RidanDimensions.Space14, y = -RidanDimensions.Space40)
                        .scale(lockScale)
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space28)
            ) {
                Canvas(
                    modifier = Modifier
                        .offset { IntOffset(0, (floatProgress * RidanDimensions.Space4.toPx()).roundToInt()) }
                        .size(RidanDimensions.Space56)
                ) {
                    val strokePx = RidanDimensions.StrokeMedium.toPx()
                    val bubbleWidth = size.width * 0.88f
                    val bubbleHeight = size.height * 0.68f
                    val corner = CornerRadius(RidanDimensions.Space14.toPx(), RidanDimensions.Space14.toPx())
                    drawRoundRect(
                        color = RidanColors.SoftButter,
                        topLeft = Offset.Zero,
                        size = Size(bubbleWidth, bubbleHeight),
                        cornerRadius = corner
                    )
                    drawRoundRect(
                        color = inkColor,
                        topLeft = Offset.Zero,
                        size = Size(bubbleWidth, bubbleHeight),
                        cornerRadius = corner,
                        style = Stroke(width = strokePx)
                    )
                    val dotY = bubbleHeight * 0.5f
                    val dotRadius = RidanDimensions.Space2.toPx()
                    drawCircle(color = inkColor, radius = dotRadius, center = Offset(bubbleWidth * 0.30f, dotY))
                    drawCircle(color = inkColor, radius = dotRadius, center = Offset(bubbleWidth * 0.50f, dotY))
                    drawCircle(color = inkColor, radius = dotRadius, center = Offset(bubbleWidth * 0.70f, dotY))
                }

                Canvas(
                    modifier = Modifier
                        .offset { IntOffset(0, (-floatProgress * RidanDimensions.Space4.toPx()).roundToInt()) }
                        .size(RidanDimensions.Space48)
                ) {
                    val strokePx = RidanDimensions.StrokeMedium.toPx()
                    val glassCenter = Offset(size.width * 0.40f, size.height * 0.40f)
                    val glassRadius = size.width * 0.32f
                    drawCircle(color = RidanColors.White, radius = glassRadius, center = glassCenter)
                    drawCircle(
                        color = inkColor,
                        radius = glassRadius,
                        center = glassCenter,
                        style = Stroke(width = strokePx)
                    )
                    drawLine(
                        color = inkColor,
                        start = Offset(
                            glassCenter.x + glassRadius * 0.70f,
                            glassCenter.y + glassRadius * 0.70f
                        ),
                        end = Offset(size.width * 0.88f, size.height * 0.88f),
                        strokeWidth = strokePx,
                        cap = StrokeCap.Round
                    )
                }

                Canvas(
                    modifier = Modifier
                        .offset { IntOffset(0, (floatProgress * RidanDimensions.Space4.toPx()).roundToInt()) }
                        .width(RidanDimensions.Space56)
                        .height(RidanDimensions.Space40)
                ) {
                    val strokePx = RidanDimensions.StrokeMedium.toPx()
                    val corner = CornerRadius(RidanDimensions.Space10.toPx(), RidanDimensions.Space10.toPx())
                    drawRoundRect(
                        color = emeraldColor,
                        topLeft = Offset.Zero,
                        size = size,
                        cornerRadius = corner
                    )
                    drawRoundRect(
                        color = inkColor,
                        topLeft = Offset.Zero,
                        size = size,
                        cornerRadius = corner,
                        style = Stroke(width = strokePx)
                    )
                    val flapPath = Path().apply {
                        moveTo(size.width * 0.10f, size.height * 0.16f)
                        lineTo(size.width * 0.50f, size.height * 0.56f)
                        lineTo(size.width * 0.90f, size.height * 0.16f)
                    }
                    drawPath(
                        path = flapPath,
                        color = inkColor,
                        style = Stroke(
                            width = strokePx,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }
            }
        }
    }
}
