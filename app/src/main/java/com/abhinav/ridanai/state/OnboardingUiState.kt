package com.abhinav.ridanai.state

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import com.abhinav.ridanai.data.FeedAppsSource
import com.abhinav.ridanai.data.IntroSlidesSource
import com.abhinav.ridanai.data.PenaltyOptionsSource
import com.abhinav.ridanai.data.model.FeedApp
import com.abhinav.ridanai.data.model.IntroSlide
import com.abhinav.ridanai.data.model.PenaltyOption
import com.abhinav.ridanai.data.model.PermissionType
import com.abhinav.ridanai.data.model.WeeklyCapOption

@Immutable
sealed interface PauseReason {
    @Immutable
    data class Preset(@param:StringRes val textRes: Int) : PauseReason

    @Immutable
    data class Custom(val text: String) : PauseReason
}

@Immutable
data class OnboardingUiState(
    val introSlideIndex: Int = OnboardingDefaults.InitialIntroSlideIndex,
    val installedFeedApps: List<FeedApp> = FeedAppsSource.apps,
    val selectedFeedAppIds: Set<String> = emptySet(),
    val isRequestAppSheetVisible: Boolean = false,
    val requestedAppNameInput: String = OnboardingDefaults.EmptyText,
    val confirmedRequestedAppName: String? = null,
    val customReasons: List<PauseReason.Custom> = emptyList(),
    val selectedReason: PauseReason? = null,
    val isCustomReasonSheetVisible: Boolean = false,
    val customReasonDraft: String = OnboardingDefaults.EmptyText,
    val dailyLimitMinutes: Int = OnboardingDefaults.DailyLimitDefaultMinutes,
    val isBedtimeLockEnabled: Boolean = OnboardingDefaults.DefaultBedtimeLockEnabled,
    val selectedPenaltyAmountInr: Int = PenaltyOptionsSource.PenaltyDefaultInr,
    val selectedWeeklyCapAmountInr: Int = PenaltyOptionsSource.WeeklyCapDefaultInr,
    val draftWeeklyCapAmountInr: Int = PenaltyOptionsSource.WeeklyCapDefaultInr,
    val isWeeklyCapSheetVisible: Boolean = false,
    val grantedPermissions: Set<PermissionType> = emptySet()
) {
    val currentIntroSlide: IntroSlide?
        get() = IntroSlidesSource.slides.getOrNull(introSlideIndex)

    val isFirstIntroSlide: Boolean
        get() = introSlideIndex <= OnboardingDefaults.InitialIntroSlideIndex

    val isLastIntroSlide: Boolean
        get() = introSlideIndex >= IntroSlidesSource.slides.lastIndex

    val selectedFeedCount: Int
        get() = selectedFeedAppIds.size

    val canContinueFromFeedSelection: Boolean
        get() = selectedFeedAppIds.isNotEmpty()

    val canSubmitAppRequest: Boolean
        get() = requestedAppNameInput.isNotBlank()

    val canSaveCustomReason: Boolean
        get() = customReasonDraft.isNotBlank()

    val canContinueFromReasonLimits: Boolean
        get() = selectedReason != null

    val estimatedDailySavingsMinutes: Int
        get() = (OnboardingDefaults.EstimatedBaselineUsageMinutes - dailyLimitMinutes).coerceAtLeast(0)

    val selectedPenaltyOption: PenaltyOption
        get() = PenaltyOptionsSource.penaltyOptions.firstOrNull {
            it.amountInr == selectedPenaltyAmountInr
        } ?: PenaltyOptionsSource.penaltyOptions.first()

    val selectedWeeklyCapOption: WeeklyCapOption
        get() = PenaltyOptionsSource.weeklyCapOptions.firstOrNull {
            it.amountInr == selectedWeeklyCapAmountInr
        } ?: PenaltyOptionsSource.weeklyCapOptions.first()

    val canContinueFromGuardSetup: Boolean
        get() = PermissionType.ACCESSIBILITY in grantedPermissions
}
