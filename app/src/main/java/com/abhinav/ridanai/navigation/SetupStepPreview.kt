package com.abhinav.ridanai.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanAmbientBackground
import com.abhinav.ridanai.components.RidanBottomNavBar
import com.abhinav.ridanai.components.RidanScreenHeader
import com.abhinav.ridanai.components.RidanStepProgressBar
import com.abhinav.ridanai.components.RidanTopBar
import com.abhinav.ridanai.components.RidanTopBarTrailing
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun SetupStepPreview(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    RidanAmbientBackground(
        backgroundColor = RidanTheme.colors.canvasFeedSelection,
        glowColor = RidanTheme.colors.glowFeedSelection,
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
            RidanTopBar(
                trailing = RidanTopBarTrailing.StepCounter(
                    current = OnboardingDefaults.InitialSetupStep,
                    total = OnboardingDefaults.TotalSetupSteps
                )
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space12))

            RidanStepProgressBar(
                totalSteps = OnboardingDefaults.TotalSetupSteps,
                currentStep = OnboardingDefaults.InitialSetupStep
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space40))

            RidanScreenHeader(
                title = stringResource(R.string.setup_preview_title),
                subtitle = stringResource(R.string.setup_preview_subtitle)
            )

            Spacer(modifier = Modifier.weight(1f))

            RidanBottomNavBar(
                primaryText = stringResource(R.string.setup_preview_back),
                onPrimaryClick = onBackClick,
                onBackClick = onBackClick,
                showArrow = false
            )
        }
    }
}
