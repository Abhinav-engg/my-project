package com.abhinav.ridanai.state

import com.abhinav.ridanai.data.model.FeedApp
import com.abhinav.ridanai.data.model.PermissionType

sealed interface OnboardingEvent {
    data object NextIntroSlide : OnboardingEvent
    data object PreviousIntroSlide : OnboardingEvent
    data object ResetIntroStory : OnboardingEvent
    data class SetInstalledFeedApps(val apps: List<FeedApp>) : OnboardingEvent
    data class ToggleFeedApp(val appId: String) : OnboardingEvent
    data object OpenRequestAppSheet : OnboardingEvent
    data object DismissRequestAppSheet : OnboardingEvent
    data class UpdateRequestedAppName(val name: String) : OnboardingEvent
    data object SubmitAppRequest : OnboardingEvent
    data object DismissAppRequestConfirmation : OnboardingEvent
    data class SelectReason(val reason: PauseReason) : OnboardingEvent
    data object OpenCustomReasonSheet : OnboardingEvent
    data object DismissCustomReasonSheet : OnboardingEvent
    data class UpdateCustomReasonDraft(val text: String) : OnboardingEvent
    data object SaveCustomReason : OnboardingEvent
    data class UpdateDailyLimitMinutes(val minutes: Int) : OnboardingEvent
    data class ToggleBedtimeLock(val enabled: Boolean) : OnboardingEvent
    data class SelectPenaltyAmount(val amountInr: Int) : OnboardingEvent
    data object OpenWeeklyCapSheet : OnboardingEvent
    data object DismissWeeklyCapSheet : OnboardingEvent
    data class SelectDraftWeeklyCap(val amountInr: Int) : OnboardingEvent
    data object ConfirmWeeklyCap : OnboardingEvent
    data class UpdatePermissionGranted(val type: PermissionType, val granted: Boolean) : OnboardingEvent
}
