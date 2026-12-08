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

private const val StartXFraction = 0.22f
private const val StartYFraction = 0.52f
private const val MidXFraction = 0.42f
private const val MidYFraction = 0.72f
private const val EndXFraction = 0.78f
private const val EndYFraction = 0.30f

@Composable
fun RidanCheckIcon(
    modifier: Modifier = Modifier,
    color: Color = RidanTheme.colors.buttonPrimaryContent,
    size: Dp = RidanDimensions.IconSizeMedium,
    strokeWidth: Dp = RidanDimensions.StrokeThin
) {
    Canvas(modifier = modifier.size(size)) {
        val path = Path().apply {
            moveTo(this@Canvas.size.width * StartXFraction, this@Canvas.size.height * StartYFraction)
            lineTo(this@Canvas.size.width * MidXFraction, this@Canvas.size.height * MidYFraction)
            lineTo(this@Canvas.size.width * EndXFraction, this@Canvas.size.height * EndYFraction)
        }
        drawPath(
            path = path,
            color = color,
            style = Stroke(
                width = strokeWidth.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}
