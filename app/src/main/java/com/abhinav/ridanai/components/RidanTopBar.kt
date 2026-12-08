package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

sealed interface RidanTopBarTrailing {
    data object None : RidanTopBarTrailing
    data class Skip(val onClick: () -> Unit) : RidanTopBarTrailing
    data class StepCounter(val current: Int, val total: Int) : RidanTopBarTrailing
    data object StatusReady : RidanTopBarTrailing
}

@Composable
fun RidanTopBar(
    modifier: Modifier = Modifier,
    trailing: RidanTopBarTrailing = RidanTopBarTrailing.None
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(RidanDimensions.TopBarAvatarSize)
                .shadow(
                    elevation = RidanDimensions.ElevationSubtle,
                    shape = RidanShapeTokens.Pill,
                    ambientColor = RidanTheme.colors.shadowTint,
                    spotColor = RidanTheme.colors.shadowTint
                )
                .clip(RidanShapeTokens.Pill)
                .background(RidanColors.White)
                .border(
                    width = RidanDimensions.BorderHairline,
                    color = RidanTheme.colors.cardBorder,
                    shape = RidanShapeTokens.Pill
                ),
            contentAlignment = Alignment.Center
        ) {
            RidanBrandMark(color = RidanTheme.colors.ink)
        }

        Spacer(modifier = Modifier.width(RidanDimensions.Space10))

        Text(
            text = stringResource(R.string.brand_name),
            style = RidanTheme.textStyles.BrandWordmark,
            color = RidanTheme.colors.ink
        )

        Spacer(modifier = Modifier.weight(1f))

        when (trailing) {
            RidanTopBarTrailing.None -> Unit

            is RidanTopBarTrailing.Skip -> {
                Text(
                    text = stringResource(R.string.action_skip),
                    style = RidanTheme.textStyles.BodyMedium,
                    color = RidanTheme.colors.inkSecondary,
                    modifier = Modifier
                        .clip(RidanShapeTokens.SmallPillButton)
                        .clickable(onClick = trailing.onClick)
                        .padding(
                            horizontal = RidanDimensions.Space8,
                            vertical = RidanDimensions.Space4
                        )
                )
            }

            is RidanTopBarTrailing.StepCounter -> {
                val safeTotal = trailing.total.coerceAtLeast(1)
                val safeCurrent = trailing.current.coerceIn(0, safeTotal)
                Text(
                    text = stringResource(R.string.format_step_counter, safeCurrent, safeTotal),
                    style = RidanTheme.textStyles.StepCounter,
                    color = RidanTheme.colors.inkSecondary
                )
            }

            RidanTopBarTrailing.StatusReady -> {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(RidanDimensions.StatusDotSize)
                            .clip(RidanShapeTokens.Pill)
                            .background(RidanTheme.colors.emerald)
                    )
                    Spacer(modifier = Modifier.width(RidanDimensions.Space8))
                    Text(
                        text = stringResource(R.string.status_ready),
                        style = RidanTheme.textStyles.MicroLabel,
                        color = RidanTheme.colors.emeraldDark
                    )
                }
            }
        }
    }
}
