package com.abhinav.ridanai.data

import com.abhinav.ridanai.R
import com.abhinav.ridanai.data.model.IntroSlide
import com.abhinav.ridanai.data.model.IntroSlideType
import com.abhinav.ridanai.theme.RidanColors

object IntroSlidesSource {
    val slides: List<IntroSlide> = listOf(
        IntroSlide(
            type = IntroSlideType.AUTOPLAY_PROBLEM,
            titleRes = R.string.intro_slide_autoplay_title,
            subtitleRes = R.string.intro_slide_autoplay_subtitle,
            subtitleHighlightRes = R.string.intro_slide_autoplay_highlight,
            backgroundColor = RidanColors.WarmSand,
            glowColor = RidanColors.MintSage.copy(alpha = RidanColors.GlowDefaultAlpha)
        ),
        IntroSlide(
            type = IntroSlideType.HOW_FEED_LOCKS_WORK,
            titleRes = R.string.intro_slide_feed_lock_title,
            subtitleRes = R.string.intro_slide_feed_lock_subtitle,
            subtitleHighlightRes = R.string.intro_slide_feed_lock_highlight,
            backgroundColor = RidanColors.MintSage,
            glowColor = null
        ),
        IntroSlide(
            type = IntroSlideType.FIVE_SECOND_PAUSE,
            titleRes = R.string.intro_slide_pause_title,
            subtitleRes = R.string.intro_slide_pause_subtitle,
            subtitleHighlightRes = R.string.intro_slide_pause_highlight,
            backgroundColor = RidanColors.SoftPeach,
            glowColor = RidanColors.SoftButter.copy(alpha = RidanColors.GlowHighAlpha)
        ),
        IntroSlide(
            type = IntroSlideType.TIME_RECLAIMED,
            titleRes = R.string.intro_slide_progress_title,
            subtitleRes = R.string.intro_slide_progress_subtitle,
            subtitleHighlightRes = R.string.intro_slide_progress_highlight,
            backgroundColor = RidanColors.SoftSky,
            glowColor = RidanColors.MintSage.copy(alpha = RidanColors.GlowHighAlpha)
        ),
        IntroSlide(
            type = IntroSlideType.EARLY_UNLOCK_PENALTY,
            titleRes = R.string.intro_slide_penalty_title,
            subtitleRes = R.string.intro_slide_penalty_subtitle,
            subtitleHighlightRes = R.string.intro_slide_penalty_highlight,
            backgroundColor = RidanColors.SoftButter,
            glowColor = null
        )
    )
}
