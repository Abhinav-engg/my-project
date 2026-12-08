package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

private const val BodyLeftFraction = 0.12f
private const val BodyTopFraction = 0.28f
private const val BodyWidthFraction = 0.68f
private const val BodyHeightFraction = 0.44f
private const val TerminalLeftFraction = 0.84f
private const val TerminalTopFraction = 0.40f
private const val TerminalWidthFraction = 0.08f
private const val TerminalHeightFraction = 0.20f
private const val CornerFraction = 0.12f

@Composable
fun BatteryGuardIcon(
    modifier: Modifier = Modifier,
    color: Color = RidanTheme.colors.ink,
    size: Dp = RidanDimensions.IconSizeMedium
) {
    Canvas(modifier = modifier.size(size)) {
        val strokePx = RidanDimensions.StrokeThin.toPx()
        val corner = CornerRadius(this.size.width * CornerFraction, this.size.width * CornerFraction)

        drawRoundRect(
            color = color,
            topLeft = Offset(this.size.width * BodyLeftFraction, this.size.height * BodyTopFraction),
            size = Size(this.size.width * BodyWidthFraction, this.size.height * BodyHeightFraction),
            cornerRadius = corner,
            style = Stroke(width = strokePx)
        )
        drawRoundRect(
            color = color,
            topLeft = Offset(this.size.width * TerminalLeftFraction, this.size.height * TerminalTopFraction),
            size = Size(this.size.width * TerminalWidthFraction, this.size.height * TerminalHeightFraction),
            cornerRadius = corner
        )
    }
}
