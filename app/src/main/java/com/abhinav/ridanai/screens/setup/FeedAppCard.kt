package com.abhinav.ridanai.screens.setup

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.components.RidanChip
import com.abhinav.ridanai.components.RidanLockIcon
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.components.RidanToggle
import com.abhinav.ridanai.data.model.FeedApp
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun FeedAppCard(
    app: FeedApp,
    isSelected: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (isSelected) {
        RidanTheme.colors.cardBorderSelected
    } else {
        RidanTheme.colors.cardBorder
    }

    RidanSurfaceCard(
        borderColor = borderColor,
        contentPadding = PaddingValues(
            horizontal = RidanDimensions.Space16,
            vertical = RidanDimensions.Space10
        ),
        onClick = onToggle,
        modifier = modifier.defaultMinSize(minHeight = RidanDimensions.FeedCardCollapsedMinHeight)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.size(RidanDimensions.IconContainerSize)) {
                    Box(
                        modifier = Modifier
                            .size(RidanDimensions.IconContainerSize)
                            .clip(RidanShapeTokens.IconBadge)
                            .background(app.badgeColor)
                            .border(
                                width = RidanDimensions.BorderHairline,
                                color = RidanTheme.colors.ink,
                                shape = RidanShapeTokens.IconBadge
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(app.initialsRes),
                            style = RidanTheme.textStyles.AppInitials,
                            color = RidanTheme.colors.ink
                        )
                    }

                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .offset(
                                    x = RidanDimensions.LockOverlayOffset,
                                    y = RidanDimensions.LockOverlayOffset
                                )
                                .size(RidanDimensions.SmallBadgeOverlaySize)
                                .clip(RidanShapeTokens.LockBadge)
                                .background(RidanTheme.colors.ink),
                            contentAlignment = Alignment.Center
                        ) {
                            RidanLockIcon(
                                color = RidanColors.White,
                                size = RidanDimensions.IconSizeSmall
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(RidanDimensions.Space12))

                Text(
                    text = stringResource(app.nameRes),
                    style = RidanTheme.textStyles.CardTitle,
                    color = RidanTheme.colors.ink
                )

                Spacer(modifier = Modifier.width(RidanDimensions.Space8))

                RidanChip(text = stringResource(app.feedTagRes))

                Spacer(modifier = Modifier.weight(1f))

                RidanToggle(
                    checked = isSelected,
                    onCheckedChange = { onToggle() }
                )
            }

            AnimatedVisibility(visible = isSelected) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.height(RidanDimensions.Space12))
                    HorizontalDivider(
                        thickness = RidanDimensions.DividerThickness,
                        color = RidanTheme.colors.divider
                    )
                    Spacer(modifier = Modifier.height(RidanDimensions.Space10))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RidanChip(
                            text = stringResource(app.lockedLabelRes),
                            containerColor = RidanTheme.colors.pillActiveSurface,
                            contentColor = RidanTheme.colors.pillActiveText
                        )
                        Spacer(modifier = Modifier.width(RidanDimensions.Space8))
                        RidanChip(
                            text = stringResource(app.usableLabelRes),
                            containerColor = RidanTheme.colors.pillSuccessSurface,
                            contentColor = RidanTheme.colors.pillSuccessText
                        )
                    }
                }
            }
        }
    }
}
