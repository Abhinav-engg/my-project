package com.abhinav.ridanai.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

enum class AmbientGlowPlacement {
    BOTTOM_RIGHT,
    BOTTOM_LEFT,
    TOP_CENTER,
    TOP_CORNERS
}

private const val ZeroAlpha = 0f
private const val HalfFraction = 0.5f

@Composable
fun RidanAmbientBackground(
    backgroundColor: Color,
    modifier: Modifier = Modifier,
    glowColor: Color? = null,
    secondaryGlowColor: Color? = null,
    glowPlacement: AmbientGlowPlacement = AmbientGlowPlacement.BOTTOM_RIGHT,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        if (glowColor != null) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val standardRadius = (RidanDimensions.AmbientGlowSize * HalfFraction + RidanDimensions.AmbientGlowBlurRadius).toPx()
                val largeRadius = (RidanDimensions.AmbientGlowLargeSize * HalfFraction + RidanDimensions.AmbientGlowBlurRadius).toPx()
                val smallRadius = (RidanDimensions.AmbientGlowSmallSize * HalfFraction + RidanDimensions.AmbientGlowBlurRadius).toPx()
                val edgeOffset = RidanDimensions.AmbientGlowEdgeOffset.toPx()

                when (glowPlacement) {
                    AmbientGlowPlacement.BOTTOM_RIGHT -> {
                        val center = Offset(size.width - edgeOffset, size.height - edgeOffset)
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(glowColor, glowColor.copy(alpha = ZeroAlpha)),
                                center = center,
                                radius = standardRadius
                            ),
                            center = center,
                            radius = standardRadius
                        )
                    }

                    AmbientGlowPlacement.BOTTOM_LEFT -> {
                        val center = Offset(edgeOffset, size.height - edgeOffset)
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(glowColor, glowColor.copy(alpha = ZeroAlpha)),
                                center = center,
                                radius = standardRadius
                            ),
                            center = center,
                            radius = standardRadius
                        )
                    }

                    AmbientGlowPlacement.TOP_CENTER -> {
                        val topOffset = RidanDimensions.AmbientGlowTopCenterOffset.toPx() + largeRadius * HalfFraction
                        val center = Offset(size.width * HalfFraction, topOffset)
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(glowColor, glowColor.copy(alpha = ZeroAlpha)),
                                center = center,
                                radius = largeRadius
                            ),
                            center = center,
                            radius = largeRadius
                        )
                    }

                    AmbientGlowPlacement.TOP_CORNERS -> {
                        val topLeftCenter = Offset(edgeOffset * HalfFraction, edgeOffset * HalfFraction)
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(glowColor, glowColor.copy(alpha = ZeroAlpha)),
                                center = topLeftCenter,
                                radius = smallRadius
                            ),
                            center = topLeftCenter,
                            radius = smallRadius
                        )
                        if (secondaryGlowColor != null) {
                            val topRightCenter = Offset(size.width - edgeOffset * HalfFraction, edgeOffset * HalfFraction)
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(secondaryGlowColor, secondaryGlowColor.copy(alpha = ZeroAlpha)),
                                    center = topRightCenter,
                                    radius = smallRadius
                                ),
                                center = topRightCenter,
                                radius = smallRadius
                            )
                        }
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            content = content
        )
    }
}
