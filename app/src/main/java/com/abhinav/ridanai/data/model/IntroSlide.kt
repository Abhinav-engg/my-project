package com.abhinav.ridanai.data.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

enum class IntroSlideType {
    AUTOPLAY_PROBLEM,
    HOW_FEED_LOCKS_WORK,
    FIVE_SECOND_PAUSE,
    TIME_RECLAIMED,
    EARLY_UNLOCK_PENALTY
}

@Immutable
data class IntroSlide(
    val type: IntroSlideType,
    @param:StringRes val titleRes: Int,
    @param:StringRes val subtitleRes: Int,
    @param:StringRes val subtitleHighlightRes: Int,
    val backgroundColor: Color,
    val glowColor: Color?
)
