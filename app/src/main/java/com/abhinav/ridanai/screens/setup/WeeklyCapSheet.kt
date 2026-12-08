package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanBottomSheet
import com.abhinav.ridanai.components.RidanCheckIcon
import com.abhinav.ridanai.components.RidanChip
import com.abhinav.ridanai.components.RidanPrimaryButton
import com.abhinav.ridanai.data.PenaltyOptionsSource
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun WeeklyCapSheet(
    selectedCapAmountInr: Int,
    onSelectCap: (Int) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    RidanBottomSheet(
        title = stringResource(R.string.weekly_cap_sheet_title),
        onDismissRequest = onDismiss
    ) {
        Text(
            text = stringResource(R.string.weekly_cap_sheet_subtitle),
            style = RidanTheme.textStyles.BodyMedium,
            color = RidanTheme.colors.inkSecondary
        )

        Spacer(modifier = Modifier.height(RidanDimensions.Space16))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space8)
        ) {
            PenaltyOptionsSource.weeklyCapOptions.forEach { option ->
                val isSelected = option.amountInr == selectedCapAmountInr
                val containerColor = if (isSelected) {
                    RidanColors.MintSage35
                } else {
                    RidanColors.White
                }
                val borderColor = if (isSelected) {
                    RidanTheme.colors.emerald
                } else {
                    RidanTheme.colors.buttonSecondaryBorder
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = RidanDimensions.ReasonOptionMinHeight)
                        .clip(RidanShapeTokens.Input)
                        .background(containerColor)
                        .border(
                            width = RidanDimensions.BorderHairline,
                            color = borderColor,
                            shape = RidanShapeTokens.Input
                        )
                        .clickable { onSelectCap(option.amountInr) }
                        .padding(horizontal = RidanDimensions.Space16),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(option.labelRes),
                        style = RidanTheme.textStyles.CardTitle,
                        color = RidanTheme.colors.ink
                    )

                    if (option.isRecommended) {
                        RidanChip(
                            text = stringResource(option.detailRes),
                            containerColor = RidanTheme.colors.emerald,
                            contentColor = RidanColors.White
                        )
                    } else {
                        Text(
                            text = stringResource(option.detailRes),
                            style = RidanTheme.textStyles.BodySmall,
                            color = RidanTheme.colors.inkMuted
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(RidanDimensions.Space20))

        RidanPrimaryButton(
            text = stringResource(R.string.weekly_cap_save_format, selectedCapAmountInr),
            onClick = onConfirm,
            showArrow = false,
            trailingContent = {
                RidanCheckIcon(color = RidanTheme.colors.buttonPrimaryContent)
            }
        )
    }
}
