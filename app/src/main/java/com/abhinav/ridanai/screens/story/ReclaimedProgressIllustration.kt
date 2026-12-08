package com.abhinav.ridanai.screens.story

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanChip
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

private const val StreakArcStartDegrees = -90f
private const val StreakArcSweepDegrees = 250f
private const val FullCircleDegrees = 360f
private const val SparklineAlpha = 0.72f
private const val RevealDurationMillis = 850

@Composable
fun ReclaimedProgressIllustration(
    modifier: Modifier = Modifier
) {
    val revealProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        revealProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = RevealDurationMillis, easing = FastOutSlowInEasing)
        )
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space16)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(RidanDimensions.MetricCardHeightLarge),
            horizontalArrangement = Arrangement.spacedBy(RidanDimensions.Space16)
        ) {
            RidanSurfaceCard(
                containerColor = RidanTheme.colors.cardSurfaceSubtle,
                contentPadding = PaddingValues(RidanDimensions.Space16),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Box(modifier = Modifier.fillMaxHeight()) {
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val glowCenter = Offset(size.width * 0.75f, size.height * 0.25f)
                        val glowRadius = size.width * 0.65f
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    RidanColors.Emerald28,
                                    RidanColors.Emerald28.copy(alpha = 0f)
                                ),
                                center = glowCenter,
                                radius = glowRadius
                            ),
                            center = glowCenter,
                            radius = glowRadius
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxHeight(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = stringResource(R.string.intro_metric_reclaimed_label),
                            style = RidanTheme.textStyles.MicroLabel,
                            color = RidanTheme.colors.emeraldDark
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space10)) {
                            Text(
                                text = stringResource(R.string.intro_metric_reclaimed_value),
                                style = RidanTheme.textStyles.Metric,
                                color = RidanTheme.colors.ink
                            )
                            Canvas(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(RidanDimensions.Space20)
                            ) {
                                val fullSparkPath = Path().apply {
                                    moveTo(0f, size.height * 0.90f)
                                    lineTo(size.width * 0.22f, size.height * 0.62f)
                                    lineTo(size.width * 0.42f, size.height * 0.72f)
                                    lineTo(size.width * 0.62f, size.height * 0.34f)
                                    lineTo(size.width * 0.80f, size.height * 0.44f)
                                    lineTo(size.width, size.height * 0.08f)
                                }
                                val pathMeasure = PathMeasure()
                                pathMeasure.setPath(fullSparkPath, false)
                                val partialPath = Path()
                                pathMeasure.getSegment(
                                    startDistance = 0f,
                                    stopDistance = pathMeasure.length * revealProgress.value,
                                    destination = partialPath,
                                    startWithMoveTo = true
                                )
                                drawPath(
                                    path = partialPath,
                                    color = RidanColors.Emerald.copy(alpha = SparklineAlpha),
                                    style = Stroke(
                                        width = RidanDimensions.StrokeMedium.toPx(),
                                        cap = StrokeCap.Round,
                                        join = StrokeJoin.Round
                                    )
                                )
                            }
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space16)
            ) {
                RidanSurfaceCard(
                    containerColor = RidanTheme.colors.cardSurfaceSubtle,
                    contentPadding = PaddingValues(RidanDimensions.Space16),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(modifier = Modifier.fillMaxHeight()) {
                        Canvas(modifier = Modifier.matchParentSize()) {
                            val glowCenter = Offset(size.width * 0.85f, size.height * 0.55f)
                            val glowRadius = size.width * 0.50f
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        RidanColors.StreakAmber24,
                                        RidanColors.StreakAmber24.copy(alpha = 0f)
                                    ),
                                    center = glowCenter,
                                    radius = glowRadius
                                ),
                                center = glowCenter,
                                radius = glowRadius
                            )
                        }

                        Column(
                            modifier = Modifier.fillMaxHeight(),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = stringResource(R.string.intro_metric_streak_label),
                                style = RidanTheme.textStyles.MicroLabel,
                                color = RidanTheme.colors.streakAmberDark
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = stringResource(R.string.intro_metric_streak_value),
                                    style = RidanTheme.textStyles.Metric,
                                    color = RidanTheme.colors.ink
                                )
                                Canvas(modifier = Modifier.size(RidanDimensions.IntroStreakRingSize)) {
                                    val strokePx = RidanDimensions.StrokeMedium.toPx()
                                    drawArc(
                                        color = RidanColors.StreakAmber35,
                                        startAngle = 0f,
                                        sweepAngle = FullCircleDegrees,
                                        useCenter = false,
                                        style = Stroke(width = strokePx)
                                    )
                                    drawArc(
                                        color = RidanColors.StreakAmber,
                                        startAngle = StreakArcStartDegrees,
                                        sweepAngle = StreakArcSweepDegrees * revealProgress.value,
                                        useCenter = false,
                                        style = Stroke(width = strokePx, cap = StrokeCap.Round)
                                    )
                                }
                            }
                        }
                    }
                }

                RidanSurfaceCard(
                    containerColor = RidanTheme.colors.cardSurfaceSubtle,
                    contentPadding = PaddingValues(RidanDimensions.Space16),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(modifier = Modifier.fillMaxHeight()) {
                        Canvas(modifier = Modifier.matchParentSize()) {
                            val glowCenter = Offset(size.width * 0.20f, size.height * 0.30f)
                            val glowRadius = size.width * 0.55f
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        RidanColors.InkCoolMuted24,
                                        RidanColors.InkCoolMuted24.copy(alpha = 0f)
                                    ),
                                    center = glowCenter,
                                    radius = glowRadius
                                ),
                                center = glowCenter,
                                radius = glowRadius
                            )
                        }

                        Column(
                            modifier = Modifier.fillMaxHeight(),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = stringResource(R.string.intro_metric_urges_label),
                                style = RidanTheme.textStyles.MicroLabel,
                                color = RidanColors.Ink75
                            )
                            Text(
                                text = stringResource(R.string.intro_metric_urges_value),
                                style = RidanTheme.textStyles.Metric,
                                color = RidanTheme.colors.ink
                            )
                        }
                    }
                }
            }
        }

        RidanSurfaceCard(
            containerColor = RidanTheme.colors.cardSurfaceSubtle,
            contentPadding = PaddingValues(horizontal = RidanDimensions.Space16),
            modifier = Modifier.height(RidanDimensions.MetricBannerHeight)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.CenterStart
            ) {
                Canvas(modifier = Modifier.matchParentSize()) {
                    val glowCenter = Offset(size.width * 0.25f, size.height * 0.65f)
                    val glowRadius = size.width * 0.30f
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                RidanColors.PenaltyRed16,
                                RidanColors.PenaltyRed16.copy(alpha = 0f)
                            ),
                            center = glowCenter,
                            radius = glowRadius
                        ),
                        center = glowCenter,
                        radius = glowRadius
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = stringResource(R.string.intro_metric_paid_value),
                            style = RidanTheme.textStyles.Metric,
                            color = RidanTheme.colors.ink
                        )
                        Spacer(modifier = Modifier.width(RidanDimensions.Space12))
                        Text(
                            text = stringResource(R.string.intro_metric_paid_label),
                            style = RidanTheme.textStyles.MicroLabel,
                            color = RidanTheme.colors.penaltyRedDark,
                            modifier = Modifier.padding(bottom = RidanDimensions.Space4)
                        )
                    }

                    RidanChip(
                        text = stringResource(R.string.intro_metric_under_cap),
                        containerColor = RidanTheme.colors.pillSuccessSurface,
                        contentColor = RidanTheme.colors.pillSuccessText,
                        minHeight = RidanDimensions.SmallPillButtonHeight
                    )
                }
            }
        }
    }
}
