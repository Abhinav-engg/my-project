package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.abhinav.ridanai.components.RidanAmbientBackground
import com.abhinav.ridanai.components.RidanBottomNavBar
import com.abhinav.ridanai.components.RidanScreenHeader
import com.abhinav.ridanai.components.RidanStepProgressBar
import com.abhinav.ridanai.components.RidanTopBar
import com.abhinav.ridanai.components.RidanTopBarTrailing
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.theme.RidanDimensions

@Composable
fun SetupScreenScaffold(
    backgroundColor: Color,
    glowColor: Color,
    currentStep: Int,
    title: String,
    subtitle: String,
    primaryButtonText: String,
    onPrimaryClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    totalSteps: Int = OnboardingDefaults.TotalSetupSteps,
    primaryEnabled: Boolean = true,
    showArrow: Boolean = true,
    primaryLeadingContent: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    RidanAmbientBackground(
        backgroundColor = backgroundColor,
        glowColor = glowColor,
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
                    current = currentStep,
                    total = totalSteps
                )
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space12))

            RidanStepProgressBar(
                totalSteps = totalSteps,
                currentStep = currentStep
            )

            BoxWithConstraints(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = maxHeight)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(modifier = Modifier.height(RidanDimensions.Space36))

                    RidanScreenHeader(
                        title = title,
                        subtitle = subtitle
                    )

                    Spacer(modifier = Modifier.height(RidanDimensions.Space20))

                    content()

                    Spacer(modifier = Modifier.height(RidanDimensions.Space20))
                }
            }

            RidanBottomNavBar(
                primaryText = primaryButtonText,
                onPrimaryClick = onPrimaryClick,
                onBackClick = onBackClick,
                primaryEnabled = primaryEnabled,
                showArrow = showArrow,
                primaryLeadingContent = primaryLeadingContent
            )
        }
    }
}
