package com.abhinav.ridanai.screens.story

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.AmbientGlowPlacement
import com.abhinav.ridanai.components.RidanAmbientBackground
import com.abhinav.ridanai.components.RidanChip
import com.abhinav.ridanai.components.RidanPrimaryButton
import com.abhinav.ridanai.components.RidanSecondaryButton
import com.abhinav.ridanai.components.RidanTopBar
import com.abhinav.ridanai.components.RidanTopBarTrailing
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun WelcomeScreen(
    onGetStartedClick: () -> Unit,
    onLogInClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    RidanAmbientBackground(
        backgroundColor = RidanTheme.colors.canvasIntroWelcome,
        glowColor = RidanTheme.colors.badgeSand.copy(alpha = RidanColors.GlowSubtleAlpha),
        secondaryGlowColor = RidanTheme.colors.badgeSky.copy(alpha = RidanColors.GlowSubtleAlpha),
        glowPlacement = AmbientGlowPlacement.TOP_CORNERS,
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
                    Spacer(modifier = Modifier.weight(1f))

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        WelcomeStackIllustration()
                        Spacer(modifier = Modifier.height(RidanDimensions.Space24))
                        RidanChip(
                            text = stringResource(R.string.welcome_eyebrow),
                            containerColor = RidanTheme.colors.cardSurfaceSelected,
                            contentColor = RidanTheme.colors.ink,
                            borderColor = RidanTheme.colors.cardBorder,
                            minHeight = RidanDimensions.SmallPillButtonHeight
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = stringResource(R.string.welcome_title),
                        style = RidanTheme.textStyles.Display,
                        color = RidanTheme.colors.ink
                    )

                    Spacer(modifier = Modifier.height(RidanDimensions.Space16))

                    Text(
                        text = stringResource(R.string.welcome_subtitle),
                        style = RidanTheme.textStyles.BodyLarge,
                        color = RidanTheme.colors.inkSecondary
                    )

                    Spacer(modifier = Modifier.height(RidanDimensions.Space24))
                }
            }

            RidanPrimaryButton(
                text = stringResource(R.string.welcome_get_started),
                onClick = onGetStartedClick
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

            RidanSecondaryButton(
                text = stringResource(R.string.welcome_log_in),
                onClick = onLogInClick
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

            Text(
                text = stringResource(R.string.welcome_footer_note),
                style = RidanTheme.textStyles.BodySmall,
                color = RidanTheme.colors.inkMuted
            )
        }
    }
}
