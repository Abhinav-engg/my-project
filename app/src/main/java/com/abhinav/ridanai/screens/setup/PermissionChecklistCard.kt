package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanChip
import com.abhinav.ridanai.components.RidanSmallPillButton
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun PermissionChecklistCard(
    title: String,
    subtitle: String,
    badgeColor: Color,
    isGranted: Boolean,
    isPrimaryAction: Boolean,
    iconContent: @Composable () -> Unit,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    RidanSurfaceCard(
        shape = RidanShapeTokens.PermissionCard,
        contentPadding = PaddingValues(
            horizontal = RidanDimensions.Space14,
            vertical = RidanDimensions.Space12
        ),
        onClick = onActionClick,
        modifier = modifier.defaultMinSize(minHeight = RidanDimensions.PermissionCardMinHeight)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(RidanDimensions.IconContainerSize)
                    .clip(RidanShapeTokens.Pill)
                    .background(badgeColor)
                    .border(
                        width = RidanDimensions.BorderHairline,
                        color = RidanTheme.colors.ink,
                        shape = RidanShapeTokens.Pill
                    ),
                contentAlignment = Alignment.Center
            ) {
                iconContent()
            }

            Spacer(modifier = Modifier.width(RidanDimensions.Space12))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = RidanTheme.textStyles.CardTitle,
                    color = RidanTheme.colors.ink
                )
                Spacer(modifier = Modifier.height(RidanDimensions.Space2))
                Text(
                    text = subtitle,
                    style = RidanTheme.textStyles.BodySmall,
                    color = RidanTheme.colors.inkSecondary
                )
            }

            Spacer(modifier = Modifier.width(RidanDimensions.Space12))

            if (isGranted) {
                RidanChip(
                    text = stringResource(R.string.guard_action_enabled),
                    containerColor = RidanTheme.colors.pillSuccessSurface,
                    contentColor = RidanTheme.colors.pillSuccessText,
                    minHeight = RidanDimensions.SmallPillButtonHeight
                )
            } else {
                RidanSmallPillButton(
                    text = stringResource(R.string.guard_action_turn_on),
                    onClick = onActionClick,
                    filled = isPrimaryAction
                )
            }
        }
    }
}
