package com.abhinav.ridanai.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showArrow: Boolean = true,
    leadingContent: (@Composable () -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null
) {
    val containerColor = if (enabled) {
        RidanTheme.colors.buttonPrimarySurface
    } else {
        RidanTheme.colors.buttonDisabledSurface
    }
    val contentColor = if (enabled) {
        RidanTheme.colors.buttonPrimaryContent
    } else {
        RidanTheme.colors.buttonDisabledContent
    }
    val elevation = if (enabled) {
        RidanDimensions.ElevationFloating
    } else {
        RidanDimensions.ElevationNone
    }

    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RidanShapeTokens.Button,
        contentPadding = PaddingValues(horizontal = RidanDimensions.Space24),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = RidanTheme.colors.buttonDisabledSurface,
            disabledContentColor = RidanTheme.colors.buttonDisabledContent
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = RidanDimensions.ElevationNone,
            pressedElevation = RidanDimensions.ElevationNone,
            disabledElevation = RidanDimensions.ElevationNone
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(RidanDimensions.ButtonHeight)
            .shadow(
                elevation = elevation,
                shape = RidanShapeTokens.Button,
                ambientColor = RidanTheme.colors.shadowTint,
                spotColor = RidanTheme.colors.shadowTint
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (leadingContent != null) {
                leadingContent()
                Spacer(modifier = Modifier.width(RidanDimensions.Space10))
            }
            Text(
                text = text,
                style = RidanTheme.textStyles.ButtonLabel,
                color = contentColor
            )
            if (trailingContent != null) {
                Spacer(modifier = Modifier.width(RidanDimensions.Space10))
                trailingContent()
            } else if (showArrow) {
                Spacer(modifier = Modifier.width(RidanDimensions.Space12))
                RidanArrowIcon(
                    direction = RidanArrowDirection.FORWARD,
                    color = contentColor
                )
            }
        }
    }
}
