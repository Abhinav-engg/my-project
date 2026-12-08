package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanConfirmationBanner(
    message: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RidanShapeTokens.Card)
            .background(RidanTheme.colors.pillSuccessSurface)
            .border(
                width = RidanDimensions.BorderHairline,
                color = RidanColors.Emerald30,
                shape = RidanShapeTokens.Card
            )
            .padding(
                horizontal = RidanDimensions.Space16,
                vertical = RidanDimensions.Space12
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(RidanDimensions.ConfirmationBadgeSize)
                .clip(RidanShapeTokens.Pill)
                .background(RidanTheme.colors.emerald),
            contentAlignment = Alignment.Center
        ) {
            RidanCheckIcon(
                color = RidanColors.White,
                size = RidanDimensions.IconSizeSmall,
                strokeWidth = RidanDimensions.StrokeThin
            )
        }
        Spacer(modifier = Modifier.width(RidanDimensions.Space12))
        Text(
            text = message,
            style = RidanTheme.textStyles.BodyMedium,
            color = RidanTheme.colors.pillSuccessText
        )
    }
}
