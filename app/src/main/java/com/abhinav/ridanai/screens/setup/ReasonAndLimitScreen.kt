package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanChip
import com.abhinav.ridanai.components.RidanSlider
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.components.RidanToggle
import com.abhinav.ridanai.data.PresetReasonsSource
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.state.OnboardingEvent
import com.abhinav.ridanai.state.OnboardingUiState
import com.abhinav.ridanai.state.PauseReason
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme
import kotlin.math.roundToInt

@Composable
fun ReasonAndLimitScreen(
    uiState: OnboardingUiState,
    onEvent: (OnboardingEvent) -> Unit,
    onBackClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val savingsMinutes = uiState.estimatedDailySavingsMinutes
    val savingsHours = savingsMinutes / OnboardingDefaults.MinutesPerHour
    val remainingMinutes = savingsMinutes % OnboardingDefaults.MinutesPerHour
    val formattedSavings = if (savingsHours > 0) {
        stringResource(R.string.duration_hours_minutes_format, savingsHours, remainingMinutes)
    } else {
        stringResource(R.string.duration_minutes_format, remainingMinutes)
    }

    val sharedLimitLabel = when (uiState.selectedFeedCount) {
        0, OnboardingDefaults.SingleCount -> stringResource(R.string.reason_limit_shared_one)
        OnboardingDefaults.PairCount -> stringResource(R.string.reason_limit_shared_both)
        else -> stringResource(R.string.reason_limit_shared_many, uiState.selectedFeedCount)
    }

    val primaryButtonText = if (uiState.canContinueFromReasonLimits) {
        stringResource(R.string.reason_limit_cta_enabled)
    } else {
        stringResource(R.string.reason_limit_cta_disabled)
    }

    SetupScreenScaffold(
        backgroundColor = RidanTheme.colors.canvasReasonLimits,
        glowColor = RidanTheme.colors.glowReasonLimits,
        currentStep = OnboardingDefaults.SetupStepReasonLimits,
        title = stringResource(R.string.reason_limit_title),
        subtitle = stringResource(R.string.reason_limit_subtitle),
        primaryButtonText = primaryButtonText,
        onPrimaryClick = onContinueClick,
        onBackClick = onBackClick,
        primaryEnabled = uiState.canContinueFromReasonLimits,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space8)
        ) {
            PresetReasonsSource.reasonResIds.forEach { reasonResId ->
                val reason = PauseReason.Preset(reasonResId)
                ReasonOptionCard(
                    text = stringResource(reasonResId),
                    selected = uiState.selectedReason == reason,
                    onClick = { onEvent(OnboardingEvent.SelectReason(reason)) }
                )
            }

            uiState.customReasons.forEach { customReason ->
                ReasonOptionCard(
                    text = customReason.text,
                    selected = uiState.selectedReason == customReason,
                    onClick = { onEvent(OnboardingEvent.SelectReason(customReason)) }
                )
            }
        }

        Spacer(modifier = Modifier.height(RidanDimensions.Space12))

        Text(
            text = stringResource(R.string.reason_limit_write_own),
            style = RidanTheme.textStyles.CardTitle,
            color = RidanTheme.colors.ink,
            modifier = Modifier
                .clip(RidanShapeTokens.SmallPillButton)
                .clickable { onEvent(OnboardingEvent.OpenCustomReasonSheet) }
                .padding(vertical = RidanDimensions.Space6, horizontal = RidanDimensions.Space4)
        )

        Spacer(modifier = Modifier.height(RidanDimensions.Space16))

        RidanSurfaceCard(contentPadding = PaddingValues(RidanDimensions.Space16)) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.reason_limit_daily_eyebrow),
                        style = RidanTheme.textStyles.MicroLabel,
                        color = RidanTheme.colors.inkSecondary
                    )
                    if (uiState.selectedReason != null) {
                        RidanChip(
                            text = stringResource(R.string.reason_limit_saves_format, formattedSavings),
                            containerColor = RidanTheme.colors.pillSuccessSurface,
                            contentColor = RidanTheme.colors.pillSuccessText
                        )
                    }
                }

                Spacer(modifier = Modifier.height(RidanDimensions.Space12))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = stringResource(R.string.reason_limit_minutes_value, uiState.dailyLimitMinutes),
                            style = RidanTheme.textStyles.Metric,
                            color = RidanTheme.colors.ink
                        )
                        Spacer(modifier = Modifier.width(RidanDimensions.Space8))
                        Text(
                            text = stringResource(R.string.reason_limit_per_day),
                            style = RidanTheme.textStyles.BodyLarge,
                            color = RidanTheme.colors.inkSecondary
                        )
                    }
                    Text(
                        text = stringResource(R.string.reason_limit_range),
                        style = RidanTheme.textStyles.StepCounter,
                        color = RidanTheme.colors.inkSecondary
                    )
                }

                Spacer(modifier = Modifier.height(RidanDimensions.Space10))

                RidanSlider(
                    value = uiState.dailyLimitMinutes.toFloat(),
                    onValueChange = { rawValue ->
                        val step = OnboardingDefaults.DailyLimitStepMinutes
                        val snappedMinutes = (rawValue / step).roundToInt() * step
                        onEvent(OnboardingEvent.UpdateDailyLimitMinutes(snappedMinutes))
                    },
                    valueRange = OnboardingDefaults.DailyLimitMinMinutes.toFloat()..
                        OnboardingDefaults.DailyLimitMaxMinutes.toFloat(),
                    steps = OnboardingDefaults.DailyLimitSliderSteps
                )

                Spacer(modifier = Modifier.height(RidanDimensions.Space4))

                Text(
                    text = sharedLimitLabel,
                    style = RidanTheme.textStyles.BodySmall,
                    color = RidanTheme.colors.inkSubtle
                )
            }
        }

        Spacer(modifier = Modifier.height(RidanDimensions.Space16))

        RidanSurfaceCard(contentPadding = PaddingValues(RidanDimensions.Space16)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.reason_limit_bedtime_title),
                        style = RidanTheme.textStyles.CardTitle,
                        color = RidanTheme.colors.ink
                    )
                    Spacer(modifier = Modifier.height(RidanDimensions.Space4))
                    Text(
                        text = stringResource(R.string.reason_limit_bedtime_subtitle),
                        style = RidanTheme.textStyles.BodyMedium,
                        color = RidanTheme.colors.inkSecondary
                    )
                }
                Spacer(modifier = Modifier.width(RidanDimensions.Space12))
                RidanToggle(
                    checked = uiState.isBedtimeLockEnabled,
                    onCheckedChange = { enabled ->
                        onEvent(OnboardingEvent.ToggleBedtimeLock(enabled))
                    }
                )
            }
        }
    }

    if (uiState.isCustomReasonSheetVisible) {
        CustomReasonSheet(
            draft = uiState.customReasonDraft,
            canSave = uiState.canSaveCustomReason,
            onDraftChange = { onEvent(OnboardingEvent.UpdateCustomReasonDraft(it)) },
            onSave = { onEvent(OnboardingEvent.SaveCustomReason) },
            onDismiss = { onEvent(OnboardingEvent.DismissCustomReasonSheet) }
        )
    }
}
