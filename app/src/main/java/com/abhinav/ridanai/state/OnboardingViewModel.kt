package com.abhinav.ridanai.state

import androidx.lifecycle.ViewModel
import com.abhinav.ridanai.data.IntroSlidesSource
import com.abhinav.ridanai.data.PenaltyOptionsSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class OnboardingViewModel : ViewModel() {
    private val mutableUiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = mutableUiState.asStateFlow()

    fun onEvent(event: OnboardingEvent) {
        mutableUiState.update { state ->
            when (event) {
                OnboardingEvent.NextIntroSlide -> {
                    val maxIndex = IntroSlidesSource.slides.lastIndex.coerceAtLeast(
                        OnboardingDefaults.InitialIntroSlideIndex
                    )
                    state.copy(
                        introSlideIndex = (state.introSlideIndex + 1).coerceAtMost(maxIndex)
                    )
                }

                OnboardingEvent.PreviousIntroSlide -> {
                    state.copy(
                        introSlideIndex = (state.introSlideIndex - 1).coerceAtLeast(
                            OnboardingDefaults.InitialIntroSlideIndex
                        )
                    )
                }

                OnboardingEvent.ResetIntroStory -> {
                    state.copy(introSlideIndex = OnboardingDefaults.InitialIntroSlideIndex)
                }

                is OnboardingEvent.SetInstalledFeedApps -> {
                    val validIds = event.apps.mapTo(HashSet()) { it.id }
                    state.copy(
                        installedFeedApps = event.apps,
                        selectedFeedAppIds = state.selectedFeedAppIds.intersect(validIds)
                    )
                }

                is OnboardingEvent.ToggleFeedApp -> {
                    val appExists = state.installedFeedApps.any { it.id == event.appId }
                    if (!appExists) {
                        state
                    } else {
                        val updatedSelection = if (event.appId in state.selectedFeedAppIds) {
                            state.selectedFeedAppIds - event.appId
                        } else {
                            state.selectedFeedAppIds + event.appId
                        }
                        state.copy(selectedFeedAppIds = updatedSelection)
                    }
                }

                OnboardingEvent.OpenRequestAppSheet -> {
                    state.copy(isRequestAppSheetVisible = true)
                }

                OnboardingEvent.DismissRequestAppSheet -> {
                    state.copy(
                        isRequestAppSheetVisible = false,
                        requestedAppNameInput = OnboardingDefaults.EmptyText
                    )
                }

                is OnboardingEvent.UpdateRequestedAppName -> {
                    state.copy(
                        requestedAppNameInput = event.name.take(
                            OnboardingDefaults.RequestedAppNameMaxLength
                        )
                    )
                }

                OnboardingEvent.SubmitAppRequest -> {
                    val trimmedName = state.requestedAppNameInput.trim()
                    if (trimmedName.isEmpty()) {
                        state
                    } else {
                        state.copy(
                            isRequestAppSheetVisible = false,
                            requestedAppNameInput = OnboardingDefaults.EmptyText,
                            confirmedRequestedAppName = trimmedName
                        )
                    }
                }

                OnboardingEvent.DismissAppRequestConfirmation -> {
                    state.copy(confirmedRequestedAppName = null)
                }

                is OnboardingEvent.SelectReason -> {
                    state.copy(selectedReason = event.reason)
                }

                OnboardingEvent.OpenCustomReasonSheet -> {
                    state.copy(isCustomReasonSheetVisible = true)
                }

                OnboardingEvent.DismissCustomReasonSheet -> {
                    state.copy(
                        isCustomReasonSheetVisible = false,
                        customReasonDraft = OnboardingDefaults.EmptyText
                    )
                }

                is OnboardingEvent.UpdateCustomReasonDraft -> {
                    state.copy(
                        customReasonDraft = event.text.take(
                            OnboardingDefaults.CustomReasonMaxLength
                        )
                    )
                }

                OnboardingEvent.SaveCustomReason -> {
                    val trimmedReason = state.customReasonDraft.trim()
                    if (trimmedReason.isEmpty()) {
                        state
                    } else {
                        val customReason = PauseReason.Custom(trimmedReason)
                        val updatedCustomReasons = if (customReason in state.customReasons) {
                            state.customReasons
                        } else {
                            state.customReasons + customReason
                        }
                        state.copy(
                            customReasons = updatedCustomReasons,
                            selectedReason = customReason,
                            isCustomReasonSheetVisible = false,
                            customReasonDraft = OnboardingDefaults.EmptyText
                        )
                    }
                }

                is OnboardingEvent.UpdateDailyLimitMinutes -> {
                    state.copy(
                        dailyLimitMinutes = event.minutes.coerceIn(
                            OnboardingDefaults.DailyLimitMinMinutes,
                            OnboardingDefaults.DailyLimitMaxMinutes
                        )
                    )
                }

                is OnboardingEvent.ToggleBedtimeLock -> {
                    state.copy(isBedtimeLockEnabled = event.enabled)
                }

                is OnboardingEvent.SelectPenaltyAmount -> {
                    val isValidOption = PenaltyOptionsSource.penaltyOptions.any {
                        it.amountInr == event.amountInr
                    }
                    if (isValidOption) {
                        state.copy(selectedPenaltyAmountInr = event.amountInr)
                    } else {
                        state
                    }
                }

                OnboardingEvent.OpenWeeklyCapSheet -> {
                    state.copy(
                        draftWeeklyCapAmountInr = state.selectedWeeklyCapAmountInr,
                        isWeeklyCapSheetVisible = true
                    )
                }

                OnboardingEvent.DismissWeeklyCapSheet -> {
                    state.copy(isWeeklyCapSheetVisible = false)
                }

                is OnboardingEvent.SelectDraftWeeklyCap -> {
                    val isValidCap = PenaltyOptionsSource.weeklyCapOptions.any {
                        it.amountInr == event.amountInr
                    }
                    if (isValidCap) {
                        state.copy(draftWeeklyCapAmountInr = event.amountInr)
                    } else {
                        state
                    }
                }

                OnboardingEvent.ConfirmWeeklyCap -> {
                    state.copy(
                        selectedWeeklyCapAmountInr = state.draftWeeklyCapAmountInr,
                        isWeeklyCapSheetVisible = false
                    )
                }

                is OnboardingEvent.UpdatePermissionGranted -> {
                    val updatedPermissions = if (event.granted) {
                        state.grantedPermissions + event.type
                    } else {
                        state.grantedPermissions - event.type
                    }
                    state.copy(grantedPermissions = updatedPermissions)
                }
            }
        }
    }
}
