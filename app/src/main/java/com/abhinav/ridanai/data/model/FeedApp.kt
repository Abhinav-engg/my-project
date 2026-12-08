package com.abhinav.ridanai.data.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class FeedApp(
    val id: String,
    val packageName: String,
    @param:StringRes val nameRes: Int,
    @param:StringRes val initialsRes: Int,
    @param:StringRes val feedTagRes: Int,
    @param:StringRes val lockedLabelRes: Int,
    @param:StringRes val usableLabelRes: Int,
    val badgeColor: Color
)
