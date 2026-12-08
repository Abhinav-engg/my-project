package com.abhinav.ridanai.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = RidanShapeTokens.Button,
        border = BorderStroke(
            width = RidanDimensions.BorderHairline,
            color = RidanTheme.colors.buttonSecondaryBorder
        ),
        contentPadding = PaddingValues(horizontal = RidanDimensions.Space24),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = RidanTheme.colors.buttonSecondarySurface,
            contentColor = RidanTheme.colors.ink,
            disabledContainerColor = RidanTheme.colors.buttonSecondarySurface,
            disabledContentColor = RidanTheme.colors.inkDisabled
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(RidanDimensions.ButtonHeight)
            .shadow(
                elevation = RidanDimensions.ElevationSubtle,
                shape = RidanShapeTokens.Button,
                ambientColor = RidanTheme.colors.shadowTint,
                spotColor = RidanTheme.colors.shadowTint
            )
    ) {
        Text(
            text = text,
            style = RidanTheme.textStyles.ButtonLabel,
            color = if (enabled) RidanTheme.colors.ink else RidanTheme.colors.inkDisabled
        )
    }
}
