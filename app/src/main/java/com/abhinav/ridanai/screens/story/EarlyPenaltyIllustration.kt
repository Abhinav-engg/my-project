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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

private const val HalfFraction = 0.5f
private const val LeftBranchXFraction = 0.28f
private const val RightBranchXFraction = 0.72f
private const val BranchTopYFraction = 0.22f
private const val BranchBottomYFraction = 0.54f
private const val BranchControlYFraction = 0.38f
private const val SemicircleStartDegrees = 0f
private const val SemicircleSweepDegrees = 180f
private const val FlowDurationMillis = 1700
private const val SteamDurationMillis = 1300
private const val AnimationLabelPenaltyFlow = "penaltyFlow"

@Composable
fun EarlyPenaltyIllustration(
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = AnimationLabelPenaltyFlow)
    val flowProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = FlowDurationMillis, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = AnimationLabelPenaltyFlow
    )
    val steamOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = SteamDurationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = AnimationLabelPenaltyFlow
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(RidanDimensions.DarkIllustrationCardHeight)
            .clip(RidanShapeTokens.FeatureCard)
            .background(RidanColors.Ink)
            .padding(RidanDimensions.Space24)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val centerX = size.width * HalfFraction
            val startY = size.height * BranchTopYFraction
            val endY = size.height * BranchBottomYFraction
            val controlY = size.height * BranchControlYFraction
            val leftEndX = size.width * LeftBranchXFraction
            val rightEndX = size.width * RightBranchXFraction

            val leftPath = Path().apply {
                moveTo(centerX - RidanDimensions.Space8.toPx(), startY)
                cubicTo(
                    centerX - RidanDimensions.Space12.toPx(),
                    controlY,
                    leftEndX,
                    controlY,
                    leftEndX,
                    endY
                )
            }
            drawPath(
                path = leftPath,
                color = RidanColors.Emerald,
                style = Stroke(
                    width = RidanDimensions.Space6.toPx(),
                    cap = StrokeCap.Round
                )
            )

            val pathMeasure = PathMeasure()
            pathMeasure.setPath(leftPath, false)
            if (pathMeasure.length > 0f) {
                val pulsePosition = pathMeasure.getPosition(pathMeasure.length * flowProgress)
                if (pulsePosition.isSpecified) {
                    drawCircle(
                        color = RidanColors.EmeraldBright,
                        radius = RidanDimensions.Space6.toPx(),
                        center = pulsePosition
                    )
                }
            }

            val rightPath = Path().apply {
                moveTo(centerX + RidanDimensions.Space8.toPx(), startY)
                cubicTo(
                    centerX + RidanDimensions.Space12.toPx(),
                    controlY,
                    rightEndX,
                    controlY,
                    rightEndX,
                    endY
                )
            }
            drawPath(
                path = rightPath,
                color = RidanColors.InkMutedLight,
                style = Stroke(
                    width = RidanDimensions.StrokeMedium.toPx(),
                    cap = StrokeCap.Round
                )
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = RidanDimensions.Space24)
                .size(RidanDimensions.PenaltyCircleSize)
                .clip(RidanShapeTokens.Pill)
                .background(RidanColors.PenaltyRed)
                .border(
                    width = RidanDimensions.StrokeMedium,
                    color = RidanColors.White,
                    shape = RidanShapeTokens.Pill
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.intro_penalty_sample_amount),
                style = RidanTheme.textStyles.CardTitle,
                color = RidanColors.White
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = RidanDimensions.Space20),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Canvas(
                    modifier = Modifier
                        .width(RidanDimensions.Space56)
                        .height(RidanDimensions.Space48)
                ) {
                    val steamStroke = RidanDimensions.StrokeMedium.toPx()
                    val steamOffsets = listOf(0.32f, 0.50f, 0.68f)
                    val swayPx = (steamOffset - HalfFraction) * RidanDimensions.Space6.toPx()
                    steamOffsets.forEach { xRatio ->
                        val steamX = size.width * xRatio
                        val steamPath = Path().apply {
                            moveTo(steamX, size.height * 0.28f)
                            quadraticTo(
                                steamX + swayPx,
                                size.height * 0.14f,
                                steamX,
                                size.height * 0.04f
                            )
                        }
                        drawPath(
                            path = steamPath,
                            color = RidanColors.White,
                            style = Stroke(width = steamStroke, cap = StrokeCap.Round)
                        )
                    }
                    drawArc(
                        color = RidanColors.MintSage,
                        startAngle = SemicircleStartDegrees,
                        sweepAngle = SemicircleSweepDegrees,
                        useCenter = true,
                        topLeft = Offset(0f, size.height * 0.24f),
                        size = Size(size.width, size.height * 0.72f)
                    )
                }
                Spacer(modifier = Modifier.height(RidanDimensions.Space12))
                Text(
                    text = stringResource(R.string.intro_penalty_meals_share),
                    style = RidanTheme.textStyles.MicroLabel,
                    color = RidanColors.EmeraldBright
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Canvas(
                    modifier = Modifier
                        .width(RidanDimensions.Space48)
                        .height(RidanDimensions.Space32)
                ) {
                    val strokePx = RidanDimensions.StrokeMedium.toPx()
                    val corner = CornerRadius(RidanDimensions.Space10.toPx(), RidanDimensions.Space10.toPx())
                    drawRoundRect(
                        color = RidanColors.DarkSurface,
                        topLeft = Offset.Zero,
                        size = size,
                        cornerRadius = corner
                    )
                    drawRoundRect(
                        color = RidanColors.White,
                        topLeft = Offset.Zero,
                        size = size,
                        cornerRadius = corner,
                        style = Stroke(width = strokePx)
                    )
                    drawCircle(
                        color = RidanColors.InkMutedLight,
                        radius = RidanDimensions.Space6.toPx(),
                        center = Offset(size.width * HalfFraction, size.height * HalfFraction),
                        style = Stroke(width = strokePx)
                    )
                }
                Spacer(modifier = Modifier.height(RidanDimensions.Space20))
                Text(
                    text = stringResource(R.string.intro_penalty_ops_share),
                    style = RidanTheme.textStyles.MicroLabel,
                    color = RidanColors.InkMutedLight
                )
            }
        }
    }
}
