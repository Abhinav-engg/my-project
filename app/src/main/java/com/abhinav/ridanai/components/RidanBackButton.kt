package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.abhinav.ridanai.R
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backLabel = stringResource(R.string.cd_back)

    Box(
        modifier = modifier
            .size(RidanDimensions.BackButtonSize)
            .shadow(
                elevation = RidanDimensions.ElevationFloating,
                shape = RidanShapeTokens.Pill,
                ambientColor = RidanTheme.colors.shadowTint,
                spotColor = RidanTheme.colors.shadowTint
            )
            .clip(RidanShapeTokens.Pill)
            .background(RidanTheme.colors.buttonSecondarySurface)
            .border(
                width = RidanDimensions.BorderHairline,
                color = RidanTheme.colors.cardBorder,
                shape = RidanShapeTokens.Pill
            )
            .semantics {
                contentDescription = backLabel
            }
            .clickable(
                role = Role.Button,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        RidanArrowIcon(
            direction = RidanArrowDirection.BACK,
            color = RidanTheme.colors.ink
        )
    }
}
