package com.abhinav.ridanai.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanSegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onOptionSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (options.isEmpty()) return

    val safeSelectedIndex = selectedIndex.coerceIn(options.indices)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(RidanDimensions.SegmentedControlHeight)
            .clip(RidanShapeTokens.SegmentedTrack)
            .background(RidanTheme.colors.pillNeutralSurface)
            .border(
                width = RidanDimensions.BorderHairline,
                color = RidanTheme.colors.pillNeutralSurface,
                shape = RidanShapeTokens.SegmentedTrack
            )
            .padding(RidanDimensions.SegmentedControlPadding),
        verticalAlignment = Alignment.CenterVertically
    ) {
        options.forEachIndexed { index, label ->
            val isSelected = index == safeSelectedIndex
            val containerColor by animateColorAsState(
                targetValue = if (isSelected) {
                    RidanTheme.colors.pillActiveSurface
                } else {
                    RidanColors.White.copy(alpha = 0f)
                },
                label = label
            )
            val textColor by animateColorAsState(
                targetValue = if (isSelected) {
                    RidanTheme.colors.pillActiveText
                } else {
                    RidanTheme.colors.ink
                },
                label = label
            )
            val interactionSource = remember(index) { MutableInteractionSource() }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RidanShapeTokens.SegmentedThumb)
                    .background(containerColor)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        role = Role.RadioButton,
                        onClick = { onOptionSelected(index) }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    style = RidanTheme.textStyles.ButtonLabel,
                    color = textColor
                )
            }
        }
    }
}
