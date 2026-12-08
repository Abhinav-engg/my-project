package com.abhinav.ridanai.screens.setup

import android.app.AppOpsManager
import android.content.Context
import android.os.Build
import android.os.PowerManager
import android.os.Process
import android.provider.Settings
import com.abhinav.ridanai.data.model.PermissionType
import com.abhinav.ridanai.state.OnboardingDefaults

private const val ComponentPathSeparator = "/"

fun isPermissionGranted(
    context: Context,
    type: PermissionType
): Boolean {
    return runCatching {
        when (type) {
            PermissionType.USAGE_ACCESS -> {
                val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as? AppOpsManager
                    ?: return@runCatching false
                @Suppress("DEPRECATION")
                val mode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    appOps.unsafeCheckOpNoThrow(
                        AppOpsManager.OPSTR_GET_USAGE_STATS,
                        Process.myUid(),
                        context.packageName
                    )
                } else {
                    appOps.checkOpNoThrow(
                        AppOpsManager.OPSTR_GET_USAGE_STATS,
                        Process.myUid(),
                        context.packageName
                    )
                }
                mode == AppOpsManager.MODE_ALLOWED
            }

            PermissionType.OVERLAY -> Settings.canDrawOverlays(context)

            PermissionType.BATTERY_OPTIMIZATION -> {
                val powerManager = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
                    ?: return@runCatching false
                powerManager.isIgnoringBatteryOptimizations(context.packageName)
            }

            PermissionType.ACCESSIBILITY -> {
                val enabledServices = Settings.Secure.getString(
                    context.contentResolver,
                    Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
                ).orEmpty()
                val packagePrefix = context.packageName + ComponentPathSeparator
                enabledServices
                    .split(OnboardingDefaults.ServiceComponentSeparator)
                    .any { component ->
                        component.startsWith(packagePrefix)
                    }
            }
        }
    }.getOrDefault(false)
}
