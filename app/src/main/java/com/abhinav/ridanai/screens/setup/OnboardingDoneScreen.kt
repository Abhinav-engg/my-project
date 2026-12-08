package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanAmbientBackground
import com.abhinav.ridanai.components.RidanChip
import com.abhinav.ridanai.components.RidanPrimaryButton
import com.abhinav.ridanai.components.RidanScreenHeader
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.components.RidanTopBar
import com.abhinav.ridanai.components.RidanTopBarTrailing
import com.abhinav.ridanai.state.OnboardingUiState
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun OnboardingDoneScreen(
    uiState: OnboardingUiState,
    onRestartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    RidanAmbientBackground(
        backgroundColor = RidanTheme.colors.canvasIntroWelcome,
        glowColor = RidanTheme.colors.glowIntroProgress,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = RidanDimensions.ScreenHorizontalPadding,
                    end = RidanDimensions.ScreenHorizontalPadding,
                    top = RidanDimensions.ScreenTopPadding,
                    bottom = RidanDimensions.ScreenBottomPadding
                )
        ) {
            RidanTopBar(trailing = RidanTopBarTrailing.StatusReady)

            Spacer(modifier = Modifier.height(RidanDimensions.Space36))

            RidanChip(
                text = stringResource(R.string.done_eyebrow),
                containerColor = RidanTheme.colors.pillSuccessSurface,
                contentColor = RidanTheme.colors.pillSuccessText,
                minHeight = RidanDimensions.Space28
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

            RidanScreenHeader(
                title = stringResource(R.string.done_title),
                subtitle = stringResource(R.string.done_subtitle)
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space24))

            RidanSurfaceCard(contentPadding = PaddingValues(RidanDimensions.Space20)) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space12)
                ) {
                    Text(
                        text = stringResource(R.string.done_summary_feeds_format, uiState.selectedFeedCount),
                        style = RidanTheme.textStyles.CardTitle,
                        color = RidanTheme.colors.ink
                    )
                    Text(
                        text = stringResource(R.string.done_summary_limit_format, uiState.dailyLimitMinutes),
                        style = RidanTheme.textStyles.BodyMedium,
                        color = RidanTheme.colors.inkSecondary
                    )
                    Text(
                        text = stringResource(
                            R.string.done_summary_penalty_format,
                            uiState.selectedPenaltyAmountInr,
                            uiState.selectedWeeklyCapAmountInr
                        ),
                        style = RidanTheme.textStyles.BodyMedium,
                        color = RidanTheme.colors.inkSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            RidanPrimaryButton(
                text = stringResource(R.string.done_cta_restart),
                onClick = onRestartClick,
                showArrow = false
            )
        }
    }
}
