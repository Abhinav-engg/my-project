package com.abhinav.ridanai.data.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

enum class PermissionType {
    USAGE_ACCESS,
    ACCESSIBILITY,
    OVERLAY,
    BATTERY_OPTIMIZATION
}

@Immutable
data class PermissionItem(
    val type: PermissionType,
    @param:StringRes val titleRes: Int,
    @param:StringRes val subtitleRes: Int,
    val badgeColor: Color,
    val isPrimary: Boolean = false,
    val isGranted: Boolean = false
)
