package com.abhinav.ridanai.screens.story

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanCheckIcon
import com.abhinav.ridanai.components.RidanLockIcon
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

private const val CountdownArcStartDegrees = -90f
private const val FullCircleDegrees = 360f
private const val InnerArcInsetFraction = 0.09f
private const val CountdownDurationMillis = 5000
private const val TotalPauseSeconds = 5
private const val MinCountdownSecond = 1
private const val AnimationLabelCountdown = "pauseCountdown"

@Composable
fun FiveSecondPauseIllustration(
    modifier: Modifier = Modifier
) {
    val inkColor = RidanTheme.colors.ink
    val emeraldColor = RidanColors.Emerald
    val redColor = RidanTheme.colors.penaltyRed

    val infiniteTransition = rememberInfiniteTransition(label = AnimationLabelCountdown)
    val countdownProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = CountdownDurationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = AnimationLabelCountdown
    )

    val remainingSeconds = (TotalPauseSeconds - (countdownProgress * TotalPauseSeconds).toInt())
        .coerceIn(MinCountdownSecond, TotalPauseSeconds)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(RidanDimensions.StoryIllustrationHeight),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .offset(y = -RidanDimensions.Space12)
                .size(RidanDimensions.CountdownRingSize),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .shadow(
                        elevation = RidanDimensions.ElevationCard,
                        shape = RidanShapeTokens.Pill,
                        ambientColor = RidanColors.SoftButter,
                        spotColor = RidanColors.SoftButter
                    )
                    .clip(RidanShapeTokens.Pill)
                    .background(RidanColors.White)
                    .border(
                        width = RidanDimensions.StrokeMedium,
                        color = inkColor,
                        shape = RidanShapeTokens.Pill
                    ),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val arcInset = size.width * InnerArcInsetFraction
                    val arcSize = Size(
                        width = size.width - arcInset * 2f,
                        height = size.height - arcInset * 2f
                    )
                    val arcTopLeft = Offset(arcInset, arcInset)
                    val ringStroke = RidanDimensions.RingStrokeWidth.toPx()

                    drawArc(
                        color = RidanColors.Ink08,
                        startAngle = 0f,
                        sweepAngle = FullCircleDegrees,
                        useCenter = false,
                        topLeft = arcTopLeft,
                        size = arcSize,
                        style = Stroke(width = ringStroke)
                    )
                    drawArc(
                        color = emeraldColor,
                        startAngle = CountdownArcStartDegrees,
                        sweepAngle = FullCircleDegrees * countdownProgress,
                        useCenter = false,
                        topLeft = arcTopLeft,
                        size = arcSize,
                        style = Stroke(width = ringStroke, cap = StrokeCap.Round)
                    )
                    drawLine(
                        color = redColor,
                        start = Offset(size.width * 0.5f, 0f),
                        end = Offset(size.width * 0.5f, arcInset),
                        strokeWidth = RidanDimensions.StrokeMedium.toPx(),
                        cap = StrokeCap.Round
                    )
                }

                Text(
                    text = remainingSeconds.toString(),
                    style = RidanTheme.textStyles.Display,
                    color = inkColor
                )
            }

            RidanLockIcon(
                color = inkColor,
                fillColor = emeraldColor,
                hasKeyhole = true,
                size = RidanDimensions.CountdownLockBadgeSize,
                strokeWidth = RidanDimensions.StrokeMedium,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = RidanDimensions.Space4, y = -RidanDimensions.Space4)
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(x = RidanDimensions.Space24, y = -RidanDimensions.Space36)
                .shadow(
                    elevation = RidanDimensions.ElevationCard,
                    shape = RidanShapeTokens.Pill,
                    ambientColor = RidanTheme.colors.shadowTint,
                    spotColor = RidanTheme.colors.shadowTint
                )
                .clip(RidanShapeTokens.Pill)
                .background(RidanColors.SoftButter)
                .border(
                    width = RidanDimensions.StrokeMedium,
                    color = inkColor,
                    shape = RidanShapeTokens.Pill
                )
                .padding(
                    horizontal = RidanDimensions.Space16,
                    vertical = RidanDimensions.Space12
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.intro_pause_reason_sample),
                style = RidanTheme.textStyles.BodyMedium,
                color = inkColor
            )
            Spacer(modifier = Modifier.width(RidanDimensions.Space10))
            Box(
                modifier = Modifier
                    .size(RidanDimensions.CountdownCheckSize)
                    .clip(RidanShapeTokens.Pill)
                    .background(emeraldColor),
                contentAlignment = Alignment.Center
            ) {
                RidanCheckIcon(
                    color = RidanColors.White,
                    size = RidanDimensions.IconSizeSmall,
                    strokeWidth = RidanDimensions.StrokeThin
                )
            }
        }
    }
}
