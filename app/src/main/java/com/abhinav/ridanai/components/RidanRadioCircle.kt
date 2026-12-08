package com.abhinav.ridanai.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanRadioCircle(
    selected: Boolean,
    modifier: Modifier = Modifier
) {
    val fillColor by animateColorAsState(
        targetValue = if (selected) RidanTheme.colors.emerald else RidanColors.White.copy(alpha = 0f),
        label = selected.toString()
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) RidanTheme.colors.emerald else RidanTheme.colors.cardBorderSelected,
        label = selected.toString()
    )

    Box(
        modifier = modifier
            .size(RidanDimensions.RadioSize)
            .clip(RidanShapeTokens.Pill)
            .background(fillColor)
            .border(
                width = RidanDimensions.BorderHairline,
                color = borderColor,
                shape = RidanShapeTokens.Pill
            ),
        contentAlignment = Alignment.Center
    ) {
        if (selected) {
            RidanCheckIcon(
                color = RidanColors.White,
                size = RidanDimensions.IconSizeSmall,
                strokeWidth = RidanDimensions.StrokeThin
            )
        }
    }
}
