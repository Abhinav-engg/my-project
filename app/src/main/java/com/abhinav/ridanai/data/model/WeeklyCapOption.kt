package com.abhinav.ridanai.data.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable

@Immutable
data class WeeklyCapOption(
    val amountInr: Int,
    @param:StringRes val labelRes: Int,
    @param:StringRes val detailRes: Int,
    val isRecommended: Boolean = false
)
