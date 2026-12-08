package com.abhinav.ridanai.data

import com.abhinav.ridanai.R
import com.abhinav.ridanai.data.model.PenaltyOption
import com.abhinav.ridanai.data.model.WeeklyCapOption

object PenaltyOptionsSource {
    const val CharitySharePercent = 80
    const val OpsSharePercent = 20

    const val PenaltyLowInr = 25
    const val PenaltyDefaultInr = 50
    const val PenaltyHighInr = 100

    const val WeeklyCapLowInr = 150
    const val WeeklyCapDefaultInr = 250
    const val WeeklyCapHighInr = 500

    val penaltyOptions: List<PenaltyOption> = listOf(
        PenaltyOption(
            amountInr = PenaltyLowInr,
            labelRes = R.string.penalty_option_25,
            charitySharePercent = CharitySharePercent,
            opsSharePercent = OpsSharePercent
        ),
        PenaltyOption(
            amountInr = PenaltyDefaultInr,
            labelRes = R.string.penalty_option_50,
            charitySharePercent = CharitySharePercent,
            opsSharePercent = OpsSharePercent,
            isDefault = true
        ),
        PenaltyOption(
            amountInr = PenaltyHighInr,
            labelRes = R.string.penalty_option_100,
            charitySharePercent = CharitySharePercent,
            opsSharePercent = OpsSharePercent
        )
    )

    val weeklyCapOptions: List<WeeklyCapOption> = listOf(
        WeeklyCapOption(
            amountInr = WeeklyCapLowInr,
            labelRes = R.string.weekly_cap_150,
            detailRes = R.string.weekly_cap_150_detail
        ),
        WeeklyCapOption(
            amountInr = WeeklyCapDefaultInr,
            labelRes = R.string.weekly_cap_250,
            detailRes = R.string.weekly_cap_250_detail,
            isRecommended = true
        ),
        WeeklyCapOption(
            amountInr = WeeklyCapHighInr,
            labelRes = R.string.weekly_cap_500,
            detailRes = R.string.weekly_cap_500_detail
        )
    )
}
