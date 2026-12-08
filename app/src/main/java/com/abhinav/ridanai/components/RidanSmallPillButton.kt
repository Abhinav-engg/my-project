package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanSmallPillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    filled: Boolean = true,
    enabled: Boolean = true
) {
    val containerColor = when {
        !enabled -> RidanTheme.colors.buttonDisabledSurface
        filled -> RidanTheme.colors.buttonPrimarySurface
        else -> RidanTheme.colors.buttonSecondarySurface
    }
    val contentColor = when {
        !enabled -> RidanTheme.colors.buttonDisabledContent
        filled -> RidanTheme.colors.buttonPrimaryContent
        else -> RidanTheme.colors.ink
    }
    val borderModifier = if (filled || !enabled) {
        Modifier
    } else {
        Modifier.border(
            width = RidanDimensions.BorderHairline,
            color = RidanTheme.colors.buttonSecondaryBorder,
            shape = RidanShapeTokens.SmallPillButton
        )
    }

    Box(
        modifier = modifier
            .height(RidanDimensions.SmallPillButtonHeight)
            .defaultMinSize(minWidth = RidanDimensions.SmallPillButtonMinWidth)
            .clip(RidanShapeTokens.SmallPillButton)
            .background(containerColor)
            .then(borderModifier)
            .clickable(
                enabled = enabled,
                role = Role.Button,
                onClick = onClick
            )
            .padding(horizontal = RidanDimensions.Space14),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = RidanTheme.textStyles.MicroLabel,
            color = contentColor
        )
    }
}
