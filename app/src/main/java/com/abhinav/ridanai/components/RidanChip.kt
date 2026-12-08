package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanChip(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color = RidanTheme.colors.pillNeutralSurface,
    contentColor: Color = RidanTheme.colors.pillNeutralText,
    borderColor: Color? = null,
    minHeight: Dp = RidanDimensions.ChipHeight,
    textStyle: TextStyle = RidanTheme.textStyles.MicroLabel,
    leadingContent: (@Composable () -> Unit)? = null
) {
    val borderModifier = if (borderColor != null) {
        Modifier.border(
            width = RidanDimensions.BorderHairline,
            color = borderColor,
            shape = RidanShapeTokens.Pill
        )
    } else {
        Modifier
    }

    Row(
        modifier = modifier
            .defaultMinSize(minHeight = minHeight)
            .clip(RidanShapeTokens.Pill)
            .background(containerColor)
            .then(borderModifier)
            .padding(
                horizontal = RidanDimensions.ChipHorizontalPadding,
                vertical = RidanDimensions.Space4
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        if (leadingContent != null) {
            leadingContent()
            Spacer(modifier = Modifier.width(RidanDimensions.Space6))
        }
        Text(
            text = text,
            style = textStyle,
            color = contentColor
        )
    }
}
