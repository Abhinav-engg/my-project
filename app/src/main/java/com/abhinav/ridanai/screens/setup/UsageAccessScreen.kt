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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.data.model.PermissionType
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.state.OnboardingEvent
import com.abhinav.ridanai.state.OnboardingUiState
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun UsageAccessScreen(
    uiState: OnboardingUiState,
    onEvent: (OnboardingEvent) -> Unit,
    onBackClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val isGranted = PermissionType.USAGE_ACCESS in uiState.grantedPermissions

    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val granted = isPermissionGranted(context, PermissionType.USAGE_ACCESS)
                onEvent(OnboardingEvent.UpdatePermissionGranted(PermissionType.USAGE_ACCESS, granted))
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    SetupScreenScaffold(
        backgroundColor = RidanTheme.colors.canvasFeedSelection,
        glowColor = RidanTheme.colors.glowFeedSelection,
        currentStep = OnboardingDefaults.SetupStepFeedSelection,
        title = stringResource(R.string.usage_access_title),
        subtitle = stringResource(R.string.usage_access_subtitle),
        primaryButtonText = stringResource(R.string.usage_access_cta),
        onPrimaryClick = onContinueClick,
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        PermissionChecklistCard(
            title = stringResource(R.string.usage_access_card_title),
            subtitle = stringResource(R.string.usage_access_card_subtitle),
            badgeColor = RidanTheme.colors.badgeSky,
            isGranted = isGranted,
            isPrimaryAction = !isGranted,
            iconContent = {
                DisplayOverAppsIcon(color = RidanTheme.colors.ink)
            },
            onActionClick = {
                launchSystemSettings(
                    context = context,
                    action = Settings.ACTION_USAGE_ACCESS_SETTINGS,
                    usePackageUri = true
                )
            }
        )

        Spacer(modifier = Modifier.height(RidanDimensions.Space16))

        RidanSurfaceCard(contentPadding = PaddingValues(RidanDimensions.Space20)) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space12)
            ) {
                listOf(
                    R.string.usage_access_bullet_local,
                    R.string.usage_access_bullet_selected,
                    R.string.usage_access_bullet_limit
                ).forEach { bulletRes ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(RidanDimensions.GuardCheckDotSize)
                                .clip(RidanShapeTokens.Pill)
                                .background(RidanTheme.colors.emerald)
                        )
                        Spacer(modifier = Modifier.width(RidanDimensions.Space12))
                        Text(
                            text = stringResource(bulletRes),
                            style = RidanTheme.textStyles.BodyMedium,
                            color = RidanTheme.colors.ink
                        )
                    }
                }
            }
        }
    }
}
