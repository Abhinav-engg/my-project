package com.abhinav.ridanai.data.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable

private const val PercentDivisor = 100

@Immutable
data class PenaltyOption(
    val amountInr: Int,
    @param:StringRes val labelRes: Int,
    val charitySharePercent: Int,
    val opsSharePercent: Int,
    val isDefault: Boolean = false
) {
    val charityAmountInr: Int
        get() = (amountInr * charitySharePercent) / PercentDivisor

    val opsAmountInr: Int
        get() = (amountInr * opsSharePercent) / PercentDivisor
}
