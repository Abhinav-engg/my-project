package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.abhinav.ridanai.components.RidanRadioCircle
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun ReasonOptionCard(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = if (selected) {
        RidanTheme.colors.cardSurfaceSelected
    } else {
        RidanTheme.colors.cardSurface
    }
    val borderColor = if (selected) {
        RidanTheme.colors.cardBorderActive
    } else {
        RidanTheme.colors.cardBorder
    }

    RidanSurfaceCard(
        containerColor = containerColor,
        borderColor = borderColor,
        contentPadding = PaddingValues(
            horizontal = RidanDimensions.Space16,
            vertical = RidanDimensions.Space12
        ),
        onClick = onClick,
        modifier = modifier.defaultMinSize(minHeight = RidanDimensions.ReasonOptionMinHeight)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = text,
                style = RidanTheme.textStyles.BodyMedium,
                color = RidanTheme.colors.ink,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(RidanDimensions.Space12))
            RidanRadioCircle(selected = selected)
        }
    }
}
