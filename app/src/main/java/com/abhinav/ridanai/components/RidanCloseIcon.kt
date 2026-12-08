package com.abhinav.ridanai.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

private const val InsetFraction = 0.24f
private const val FarFraction = 0.76f

@Composable
fun RidanCloseIcon(
    modifier: Modifier = Modifier,
    color: Color = RidanTheme.colors.ink,
    size: Dp = RidanDimensions.IconSizeMedium
) {
    Canvas(modifier = modifier.size(size)) {
        val strokeWidth = RidanDimensions.StrokeThin.toPx()
        val start = this.size.width * InsetFraction
        val end = this.size.width * FarFraction
        drawLine(
            color = color,
            start = Offset(start, start),
            end = Offset(end, end),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            color = color,
            start = Offset(end, start),
            end = Offset(start, end),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
    }
}
