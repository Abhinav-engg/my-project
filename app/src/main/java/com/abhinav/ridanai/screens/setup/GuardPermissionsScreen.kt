package com.abhinav.ridanai.screens.setup

import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanLockIcon
import com.abhinav.ridanai.data.model.PermissionType
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.state.OnboardingEvent
import com.abhinav.ridanai.state.OnboardingUiState
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun GuardPermissionsScreen(
    uiState: OnboardingUiState,
    onEvent: (OnboardingEvent) -> Unit,
    onOpenAccessibilityConsent: () -> Unit,
    onBackClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                listOf(
                    PermissionType.ACCESSIBILITY,
                    PermissionType.OVERLAY,
                    PermissionType.BATTERY_OPTIMIZATION
                ).forEach { type ->
                    val granted = isPermissionGranted(context, type)
                    onEvent(OnboardingEvent.UpdatePermissionGranted(type, granted))
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val manufacturer = Build.MANUFACTURER.lowercase()
    val isXiaomiFamily = manufacturer.contains(OnboardingDefaults.XiaomiManufacturer) ||
        manufacturer.contains(OnboardingDefaults.RedmiManufacturer) ||
        manufacturer.contains(OnboardingDefaults.PocoManufacturer)
    val batterySubtitle = if (isXiaomiFamily) {
        stringResource(R.string.guard_battery_xiaomi_subtitle)
    } else {
        stringResource(R.string.guard_battery_default_subtitle)
    }

    SetupScreenScaffold(
        backgroundColor = RidanTheme.colors.canvasGuardSetup,
        glowColor = RidanTheme.colors.glowGuardSetup,
        currentStep = OnboardingDefaults.SetupStepGuard,
        title = stringResource(R.string.guard_title),
        subtitle = stringResource(R.string.guard_subtitle),
        primaryButtonText = stringResource(R.string.guard_cta),
        onPrimaryClick = onContinueClick,
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(RidanDimensions.Space8)
        ) {
            PermissionChecklistCard(
                title = stringResource(R.string.guard_accessibility_title),
                subtitle = stringResource(R.string.guard_accessibility_subtitle),
                badgeColor = RidanTheme.colors.badgeSand,
                isGranted = PermissionType.ACCESSIBILITY in uiState.grantedPermissions,
                isPrimaryAction = true,
                iconContent = {
                    RidanLockIcon(
                        color = RidanTheme.colors.ink,
                        size = RidanDimensions.IconSizeMedium
                    )
                },
                onActionClick = onOpenAccessibilityConsent
            )

            PermissionChecklistCard(
                title = stringResource(R.string.guard_overlay_title),
                subtitle = stringResource(R.string.guard_overlay_subtitle),
                badgeColor = RidanTheme.colors.badgeSky,
                isGranted = PermissionType.OVERLAY in uiState.grantedPermissions,
                isPrimaryAction = false,
                iconContent = {
                    DisplayOverAppsIcon(color = RidanTheme.colors.ink)
                },
                onActionClick = {
                    launchSystemSettings(
                        context = context,
                        action = Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        usePackageUri = true
                    )
                }
            )

            PermissionChecklistCard(
                title = stringResource(R.string.guard_battery_title),
                subtitle = batterySubtitle,
                badgeColor = RidanTheme.colors.badgeMint,
                isGranted = PermissionType.BATTERY_OPTIMIZATION in uiState.grantedPermissions,
                isPrimaryAction = false,
                iconContent = {
                    BatteryGuardIcon(color = RidanTheme.colors.ink)
                },
                onActionClick = {
                    launchSystemSettings(
                        context = context,
                        action = Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS
                    )
                }
            )
        }
    }
}
