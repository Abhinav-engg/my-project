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

private const val BoxSizeFraction = 0.56f
private const val FrontInsetFraction = 0.34f
private const val BackInsetFraction = 0.10f
private const val CornerFraction = 0.14f

@Composable
fun DisplayOverAppsIcon(
    modifier: Modifier = Modifier,
    color: Color = RidanTheme.colors.ink,
    size: Dp = RidanDimensions.IconSizeMedium
) {
    Canvas(modifier = modifier.size(size)) {
        val strokePx = RidanDimensions.StrokeThin.toPx()
        val rectSize = Size(this.size.width * BoxSizeFraction, this.size.height * BoxSizeFraction)
        val corner = CornerRadius(this.size.width * CornerFraction, this.size.width * CornerFraction)

        drawRoundRect(
            color = color,
            topLeft = Offset(this.size.width * BackInsetFraction, this.size.height * BackInsetFraction),
            size = rectSize,
            cornerRadius = corner,
            style = Stroke(width = strokePx)
        )
        drawRoundRect(
            color = color,
            topLeft = Offset(this.size.width * FrontInsetFraction, this.size.height * FrontInsetFraction),
            size = rectSize,
            cornerRadius = corner,
            style = Stroke(width = strokePx)
        )
    }
}
