package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanSurfaceCard(
    modifier: Modifier = Modifier,
    shape: Shape = RidanShapeTokens.Card,
    containerColor: Color = RidanTheme.colors.cardSurface,
    borderColor: Color = RidanTheme.colors.cardBorder,
    borderWidth: Dp = RidanDimensions.BorderHairline,
    elevation: Dp = RidanDimensions.ElevationCard,
    contentPadding: PaddingValues = PaddingValues(RidanDimensions.Space16),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val clickModifier = if (onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else {
        Modifier
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = RidanTheme.colors.shadowTint,
                spotColor = RidanTheme.colors.shadowTint
            )
            .clip(shape)
            .background(containerColor)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = shape
            )
            .then(clickModifier)
            .padding(contentPadding),
        content = content
    )
}
