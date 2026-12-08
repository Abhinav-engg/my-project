package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanConfirmationBanner
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.state.OnboardingEvent
import com.abhinav.ridanai.state.OnboardingUiState
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun FeedSelectionScreen(
    uiState: OnboardingUiState,
    onEvent: (OnboardingEvent) -> Unit,
    onBackClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val primaryButtonText = when (uiState.selectedFeedCount) {
        0 -> stringResource(R.string.feed_selection_cta_empty)
        OnboardingDefaults.SingleCount -> stringResource(R.string.feed_selection_cta_single)
        else -> stringResource(R.string.feed_selection_cta_multiple, uiState.selectedFeedCount)
    }

    SetupScreenScaffold(
        backgroundColor = RidanTheme.colors.canvasFeedSelection,
        glowColor = RidanTheme.colors.glowFeedSelection,
        currentStep = OnboardingDefaults.SetupStepFeedSelection,
        title = stringResource(R.string.feed_selection_title),
        subtitle = stringResource(R.string.feed_selection_subtitle),
        primaryButtonText = primaryButtonText,
        onPrimaryClick = onContinueClick,
        onBackClick = onBackClick,
        primaryEnabled = uiState.canContinueFromFeedSelection,
        modifier = modifier
    ) {
        if (uiState.installedFeedApps.isEmpty()) {
            EmptyFeedAppsCard(
                onRequestAppClick = { onEvent(OnboardingEvent.OpenRequestAppSheet) }
            )
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space8)
            ) {
                uiState.installedFeedApps.forEach { app ->
                    FeedAppCard(
                        app = app,
                        isSelected = app.id in uiState.selectedFeedAppIds,
                        onToggle = { onEvent(OnboardingEvent.ToggleFeedApp(app.id)) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.feed_selection_footer_prefix),
                    style = RidanTheme.textStyles.BodySmall,
                    color = RidanTheme.colors.inkMuted
                )
                Text(
                    text = stringResource(R.string.feed_selection_footer_link),
                    style = RidanTheme.textStyles.BodySmall.copy(
                        textDecoration = TextDecoration.Underline
                    ),
                    color = RidanTheme.colors.ink,
                    modifier = Modifier.clickable {
                        onEvent(OnboardingEvent.OpenRequestAppSheet)
                    }
                )
            }
        }

        val confirmedApp = uiState.confirmedRequestedAppName
        if (confirmedApp != null) {
            Spacer(modifier = Modifier.height(RidanDimensions.Space16))
            RidanConfirmationBanner(
                message = stringResource(R.string.feed_request_confirmed_format, confirmedApp)
            )
        }
    }

    if (uiState.isRequestAppSheetVisible) {
        RequestAppSheet(
            appName = uiState.requestedAppNameInput,
            canSubmit = uiState.canSubmitAppRequest,
            onAppNameChange = { onEvent(OnboardingEvent.UpdateRequestedAppName(it)) },
            onSubmit = { onEvent(OnboardingEvent.SubmitAppRequest) },
            onDismiss = { onEvent(OnboardingEvent.DismissRequestAppSheet) }
        )
    }
}
