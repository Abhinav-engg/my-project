package com.abhinav.ridanai.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

private const val LeftXFraction = 0.36f
private const val RightXFraction = 0.64f
private const val TopYFraction = 0.25f
private const val CenterYFraction = 0.50f
private const val BottomYFraction = 0.75f

@Composable
fun RidanChevronIcon(
    modifier: Modifier = Modifier,
    color: Color = RidanTheme.colors.ink,
    size: Dp = RidanDimensions.IconSizeMedium
) {
    Canvas(modifier = modifier.size(size)) {
        val path = Path().apply {
            moveTo(this@Canvas.size.width * LeftXFraction, this@Canvas.size.height * TopYFraction)
            lineTo(this@Canvas.size.width * RightXFraction, this@Canvas.size.height * CenterYFraction)
            lineTo(this@Canvas.size.width * LeftXFraction, this@Canvas.size.height * BottomYFraction)
        }
        drawPath(
            path = path,
            color = color,
            style = Stroke(
                width = RidanDimensions.StrokeThin.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}
