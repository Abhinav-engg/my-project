package com.abhinav.ridanai.screens.setup

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import com.abhinav.ridanai.state.OnboardingDefaults

fun launchSystemSettings(
    context: Context,
    action: String,
    usePackageUri: Boolean = false
) {
    val packageUri = Uri.fromParts(
        OnboardingDefaults.PackageUriScheme,
        context.packageName,
        null
    )
    val primaryIntent = Intent(action).apply {
        if (usePackageUri) {
            data = packageUri
        }
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    val primaryLaunched = runCatching {
        context.startActivity(primaryIntent)
    }.isSuccess

    if (primaryLaunched) return

    if (usePackageUri) {
        val actionOnlyIntent = Intent(action).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val actionOnlyLaunched = runCatching {
            context.startActivity(actionOnlyIntent)
        }.isSuccess
        if (actionOnlyLaunched) return
    }

    val fallbackIntent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
        data = packageUri
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    runCatching {
        context.startActivity(fallbackIntent)
    }
}
