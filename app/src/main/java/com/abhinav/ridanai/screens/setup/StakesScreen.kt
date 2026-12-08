package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanChevronIcon
import com.abhinav.ridanai.components.RidanChip
import com.abhinav.ridanai.components.RidanLockIcon
import com.abhinav.ridanai.components.RidanSegmentedControl
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.data.PenaltyOptionsSource
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.state.OnboardingEvent
import com.abhinav.ridanai.state.OnboardingUiState
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

private const val PercentDivisorFloat = 100f

@Composable
fun StakesScreen(
    uiState: OnboardingUiState,
    onEvent: (OnboardingEvent) -> Unit,
    onBackClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedOption = uiState.selectedPenaltyOption
    val options = PenaltyOptionsSource.penaltyOptions
    val selectedIndex = options.indexOfFirst { it.amountInr == selectedOption.amountInr }
        .coerceAtLeast(0)
    val charityFraction = PenaltyOptionsSource.CharitySharePercent / PercentDivisorFloat

    SetupScreenScaffold(
        backgroundColor = RidanTheme.colors.canvasCommitment,
        glowColor = RidanTheme.colors.glowCommitment,
        currentStep = OnboardingDefaults.SetupStepStakes,
        title = stringResource(R.string.stakes_title),
        subtitle = stringResource(R.string.stakes_subtitle),
        primaryButtonText = stringResource(R.string.stakes_cta),
        onPrimaryClick = onContinueClick,
        onBackClick = onBackClick,
        showArrow = false,
        primaryLeadingContent = {
            RidanLockIcon(
                color = RidanTheme.colors.buttonPrimaryContent,
                size = RidanDimensions.IconSizeMedium
            )
        },
        modifier = modifier
    ) {
        RidanSurfaceCard(
            shape = RidanShapeTokens.FeatureCard,
            contentPadding = PaddingValues(RidanDimensions.Space20),
            modifier = Modifier.defaultMinSize(minHeight = RidanDimensions.PenaltyCardMinHeight)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RidanChip(
                    text = stringResource(R.string.stakes_limit_pill_format, uiState.dailyLimitMinutes),
                    containerColor = RidanTheme.colors.pillNeutralSurface,
                    contentColor = RidanTheme.colors.ink,
                    minHeight = RidanDimensions.Space28,
                    textStyle = RidanTheme.textStyles.BodySmall,
                    leadingContent = {
                        RidanLockIcon(
                            color = RidanTheme.colors.ink,
                            size = RidanDimensions.IconSizeSmall
                        )
                    }
                )

                Text(
                    text = stringResource(selectedOption.labelRes),
                    style = RidanTheme.textStyles.Metric,
                    color = RidanTheme.colors.penaltyRed
                )
            }

            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

            Text(
                text = stringResource(R.string.stakes_eyebrow),
                style = RidanTheme.textStyles.MicroLabel,
                color = RidanTheme.colors.inkSecondary
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space10))

            RidanSegmentedControl(
                options = options.map { stringResource(it.labelRes) },
                selectedIndex = selectedIndex,
                onOptionSelected = { index ->
                    options.getOrNull(index)?.let { chosen ->
                        onEvent(OnboardingEvent.SelectPenaltyAmount(chosen.amountInr))
                    }
                }
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space14))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(RidanDimensions.PenaltyBarHeight)
                    .clip(RidanShapeTokens.Pill)
                    .background(RidanTheme.colors.pillNeutralSurface)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(charityFraction)
                        .height(RidanDimensions.PenaltyBarHeight)
                        .clip(RidanShapeTokens.Pill)
                        .background(RidanColors.Emerald)
                )
            }

            Spacer(modifier = Modifier.height(RidanDimensions.Space12))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.stakes_charity_split),
                    style = RidanTheme.textStyles.BodySmall,
                    color = RidanTheme.colors.emeraldDark
                )
                Text(
                    text = stringResource(R.string.stakes_amount_inr_format, selectedOption.charityAmountInr),
                    style = RidanTheme.textStyles.MicroLabel,
                    color = RidanTheme.colors.emeraldDark
                )
            }

            Spacer(modifier = Modifier.height(RidanDimensions.Space4))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.stakes_ops_split),
                    style = RidanTheme.textStyles.BodySmall,
                    color = RidanTheme.colors.inkSubtle
                )
                Text(
                    text = stringResource(R.string.stakes_amount_inr_format, selectedOption.opsAmountInr),
                    style = RidanTheme.textStyles.MicroLabel,
                    color = RidanTheme.colors.inkSubtle
                )
            }

            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

            HorizontalDivider(
                thickness = RidanDimensions.DividerThickness,
                color = RidanTheme.colors.divider
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space12))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RidanShapeTokens.IconBadge)
                    .clickable { onEvent(OnboardingEvent.OpenWeeklyCapSheet) }
                    .padding(vertical = RidanDimensions.Space4),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(
                            R.string.stakes_weekly_max_format,
                            uiState.selectedWeeklyCapAmountInr
                        ),
                        style = RidanTheme.textStyles.CardTitle,
                        color = RidanTheme.colors.ink
                    )
                    Spacer(modifier = Modifier.height(RidanDimensions.Space2))
                    Text(
                        text = stringResource(R.string.stakes_weekly_max_subtitle),
                        style = RidanTheme.textStyles.BodySmall,
                        color = RidanTheme.colors.inkSubtle
                    )
                }
                RidanChevronIcon(color = RidanTheme.colors.ink)
            }
        }

        Spacer(modifier = Modifier.height(RidanDimensions.Space16))

        Text(
            text = stringResource(R.string.stakes_footer_note),
            style = RidanTheme.textStyles.BodySmall,
            color = RidanTheme.colors.inkMuted
        )
    }

    if (uiState.isWeeklyCapSheetVisible) {
        WeeklyCapSheet(
            selectedCapAmountInr = uiState.draftWeeklyCapAmountInr,
            onSelectCap = { onEvent(OnboardingEvent.SelectDraftWeeklyCap(it)) },
            onConfirm = { onEvent(OnboardingEvent.ConfirmWeeklyCap) },
            onDismiss = { onEvent(OnboardingEvent.DismissWeeklyCapSheet) }
        )
    }
}
