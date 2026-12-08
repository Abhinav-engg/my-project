package com.abhinav.ridanai.screens.setup

import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanLockIcon
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun AccessibilityConsentScreen(
    onBackClick: () -> Unit,
    onConsentConfirmed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val disclosures = listOf(
        R.string.accessibility_consent_point_1_title to R.string.accessibility_consent_point_1_body,
        R.string.accessibility_consent_point_2_title to R.string.accessibility_consent_point_2_body,
        R.string.accessibility_consent_point_3_title to R.string.accessibility_consent_point_3_body
    )

    SetupScreenScaffold(
        backgroundColor = RidanTheme.colors.canvasGuardSetup,
        glowColor = RidanTheme.colors.glowGuardSetup,
        currentStep = OnboardingDefaults.SetupStepGuard,
        title = stringResource(R.string.accessibility_consent_title),
        subtitle = stringResource(R.string.accessibility_consent_subtitle),
        primaryButtonText = stringResource(R.string.accessibility_consent_cta),
        onPrimaryClick = {
            launchSystemSettings(
                context = context,
                action = Settings.ACTION_ACCESSIBILITY_SETTINGS
            )
            onConsentConfirmed()
        },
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
        RidanSurfaceCard(contentPadding = PaddingValues(RidanDimensions.Space20)) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space16)
            ) {
                disclosures.forEachIndexed { index, (titleRes, bodyRes) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(RidanDimensions.GuardCheckDotSize)
                                .clip(RidanShapeTokens.Pill)
                                .background(RidanTheme.colors.emerald)
                                .align(Alignment.CenterVertically)
                        )
                        Spacer(modifier = Modifier.width(RidanDimensions.Space12))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(titleRes),
                                style = RidanTheme.textStyles.CardTitle,
                                color = RidanTheme.colors.ink
                            )
                            Spacer(modifier = Modifier.height(RidanDimensions.Space4))
                            Text(
                                text = stringResource(bodyRes),
                                style = RidanTheme.textStyles.BodySmall,
                                color = RidanTheme.colors.inkSecondary
                            )
                        }
                    }

                    if (index < disclosures.lastIndex) {
                        HorizontalDivider(
                            thickness = RidanDimensions.DividerThickness,
                            color = RidanTheme.colors.divider
                        )
                    }
                }
            }
        }
    }
}
