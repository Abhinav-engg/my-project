package com.abhinav.ridanai.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

private const val BodyLeftFraction = 0.20f
private const val BodyTopFraction = 0.45f
private const val BodyWidthFraction = 0.60f
private const val BodyHeightFraction = 0.43f
private const val BodyRadiusFraction = 0.14f
private const val ShackleLeftFraction = 0.30f
private const val ShackleRightFraction = 0.70f
private const val ShackleTopFraction = 0.14f
private const val ShackleCurveStartYFraction = 0.32f
private const val CenterXFraction = 0.50f
private const val KeyholeYFraction = 0.67f
private const val KeyholeRadiusFraction = 0.06f

@Composable
fun RidanLockIcon(
    modifier: Modifier = Modifier,
    color: Color = RidanTheme.colors.ink,
    fillColor: Color? = null,
    hasKeyhole: Boolean = false,
    size: Dp = RidanDimensions.IconSizeSmall,
    strokeWidth: Dp = RidanDimensions.StrokeThin
) {
    Canvas(modifier = modifier.size(size)) {
        val strokePx = strokeWidth.toPx()
        val strokeStyle = Stroke(
            width = strokePx,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )
        val cornerRadius = this.size.width * BodyRadiusFraction
        val bodyTopLeft = Offset(
            this.size.width * BodyLeftFraction,
            this.size.height * BodyTopFraction
        )
        val bodySize = Size(
            this.size.width * BodyWidthFraction,
            this.size.height * BodyHeightFraction
        )
        val bodyCorner = CornerRadius(cornerRadius, cornerRadius)

        val shackleLeft = this.size.width * ShackleLeftFraction
        val shackleRight = this.size.width * ShackleRightFraction
        val bodyTop = this.size.height * BodyTopFraction
        val curveTop = this.size.height * ShackleTopFraction
        val curveStartY = this.size.height * ShackleCurveStartYFraction
        val centerX = this.size.width * CenterXFraction

        val shacklePath = Path().apply {
            moveTo(shackleLeft, bodyTop)
            lineTo(shackleLeft, curveStartY)
            quadraticTo(shackleLeft, curveTop, centerX, curveTop)
            quadraticTo(shackleRight, curveTop, shackleRight, curveStartY)
            lineTo(shackleRight, bodyTop)
        }
        drawPath(
            path = shacklePath,
            color = color,
            style = strokeStyle
        )

        if (fillColor != null) {
            drawRoundRect(
                color = fillColor,
                topLeft = bodyTopLeft,
                size = bodySize,
                cornerRadius = bodyCorner
            )
        }

        drawRoundRect(
            color = color,
            topLeft = bodyTopLeft,
            size = bodySize,
            cornerRadius = bodyCorner,
            style = strokeStyle
        )

        if (hasKeyhole) {
            drawCircle(
                color = color,
                radius = this.size.width * KeyholeRadiusFraction,
                center = Offset(centerX, this.size.height * KeyholeYFraction)
            )
        }
    }
}
