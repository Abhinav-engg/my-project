package com.abhinav.ridanai.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

private const val ArcStartAngleDegrees = 130f
private const val ArcSweepAngleDegrees = 280f
private const val DomeWidthFraction = 0.72f
private const val DomeHeightFraction = 0.72f
private const val DomeTopFraction = 0.10f
private const val LegWidthFraction = 0.24f
private const val BaseYFraction = 0.88f
private const val LegTopYFraction = 0.75f
private const val LeftLegStartFraction = 0.14f
private const val LeftLegInnerFraction = 0.38f
private const val RightLegInnerFraction = 0.62f
private const val RightLegEndFraction = 0.86f

@Composable
fun RidanBrandMark(
    modifier: Modifier = Modifier,
    color: Color = RidanTheme.colors.ink,
    size: Dp = RidanDimensions.IconSizeBrandMark
) {
    Canvas(modifier = modifier.size(size)) {
        val strokeWidth = RidanDimensions.StrokeMedium.toPx()
        val domeSize = Size(
            width = this.size.width * DomeWidthFraction,
            height = this.size.height * DomeHeightFraction
        )
        val domeTopLeft = Offset(
            x = (this.size.width - domeSize.width) * 0.5f,
            y = this.size.height * DomeTopFraction
        )
        drawArc(
            color = color,
            startAngle = ArcStartAngleDegrees,
            sweepAngle = ArcSweepAngleDegrees,
            useCenter = false,
            topLeft = domeTopLeft,
            size = domeSize,
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
        val baseY = this.size.height * BaseYFraction
        val legTopY = this.size.height * LegTopYFraction
        val leftOuterX = this.size.width * LeftLegStartFraction
        val leftInnerX = this.size.width * LeftLegInnerFraction
        val rightInnerX = this.size.width * RightLegInnerFraction
        val rightOuterX = this.size.width * RightLegEndFraction

        drawLine(
            color = color,
            start = Offset(leftOuterX, baseY),
            end = Offset(leftInnerX, baseY),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            color = color,
            start = Offset(leftInnerX, baseY),
            end = Offset(leftInnerX, legTopY),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            color = color,
            start = Offset(rightInnerX, legTopY),
            end = Offset(rightInnerX, baseY),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            color = color,
            start = Offset(rightInnerX, baseY),
            end = Offset(rightOuterX, baseY),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
    }
}
