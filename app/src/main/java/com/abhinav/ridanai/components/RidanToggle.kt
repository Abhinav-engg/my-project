package com.abhinav.ridanai.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val trackColor by animateColorAsState(
        targetValue = if (checked) {
            RidanTheme.colors.toggleTrackActive
        } else {
            RidanTheme.colors.toggleTrackInactive
        },
        label = checked.toString()
    )

    val thumbEndOffset = RidanDimensions.ToggleWidth -
        RidanDimensions.ToggleThumbSize -
        (RidanDimensions.ToggleThumbPadding * 2)

    val thumbOffset by animateDpAsState(
        targetValue = if (checked) thumbEndOffset else RidanDimensions.ElevationNone,
        label = checked.toString()
    )

    val borderColor = if (checked) {
        RidanTheme.colors.toggleTrackActive
    } else {
        RidanTheme.colors.cardBorder
    }

    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .size(
                width = RidanDimensions.ToggleWidth,
                height = RidanDimensions.ToggleHeight
            )
            .clip(RidanShapeTokens.ToggleTrack)
            .background(trackColor)
            .border(
                width = RidanDimensions.BorderHairline,
                color = borderColor,
                shape = RidanShapeTokens.ToggleTrack
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.Switch,
                onClick = { onCheckedChange(!checked) }
            )
            .padding(RidanDimensions.ToggleThumbPadding),
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .offset { IntOffset(thumbOffset.roundToPx(), 0) }
                .size(RidanDimensions.ToggleThumbSize)
                .shadow(
                    elevation = RidanDimensions.ElevationSubtle,
                    shape = RidanShapeTokens.Pill,
                    ambientColor = RidanTheme.colors.shadowTint,
                    spotColor = RidanTheme.colors.shadowTint
                )
                .clip(RidanShapeTokens.Pill)
                .background(RidanTheme.colors.toggleThumb)
        )
    }
}
