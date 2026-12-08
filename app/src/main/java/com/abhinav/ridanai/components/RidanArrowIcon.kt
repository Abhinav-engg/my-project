package com.abhinav.ridanai.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.Dp
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

enum class RidanArrowDirection {
    FORWARD,
    BACK
}

private const val ShaftStartFraction = 0.16f
private const val ShaftEndFraction = 0.84f
private const val HeadWingInsetFraction = 0.34f
private const val CenterFraction = 0.5f

@Composable
fun RidanArrowIcon(
    direction: RidanArrowDirection,
    modifier: Modifier = Modifier,
    color: Color = RidanTheme.colors.ink,
    size: Dp = RidanDimensions.IconSizeMedium
) {
    Canvas(modifier = modifier.size(size)) {
        val strokeWidth = RidanDimensions.StrokeMedium.toPx()
        val yCenter = this.size.height * CenterFraction
        val leftX = this.size.width * ShaftStartFraction
        val rightX = this.size.width * ShaftEndFraction
        val headOffset = this.size.height * HeadWingInsetFraction

        drawLine(
            color = color,
            start = Offset(leftX, yCenter),
            end = Offset(rightX, yCenter),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )

        val headPath = Path().apply {
            if (direction == RidanArrowDirection.FORWARD) {
                moveTo(rightX - headOffset, yCenter - headOffset)
                lineTo(rightX, yCenter)
                lineTo(rightX - headOffset, yCenter + headOffset)
            } else {
                moveTo(leftX + headOffset, yCenter - headOffset)
                lineTo(leftX, yCenter)
                lineTo(leftX + headOffset, yCenter + headOffset)
            }
        }
        drawPath(
            path = headPath,
            color = color,
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}
