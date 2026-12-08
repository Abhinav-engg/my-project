package com.abhinav.ridanai.screens.story

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.AmbientGlowPlacement
import com.abhinav.ridanai.components.RidanAmbientBackground
import com.abhinav.ridanai.components.RidanBottomNavBar
import com.abhinav.ridanai.components.RidanStepProgressBar
import com.abhinav.ridanai.components.RidanTopBar
import com.abhinav.ridanai.components.RidanTopBarTrailing
import com.abhinav.ridanai.data.IntroSlidesSource
import com.abhinav.ridanai.data.model.IntroSlideType
import com.abhinav.ridanai.state.OnboardingEvent
import com.abhinav.ridanai.state.OnboardingUiState
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

private const val SlideTransitionDurationMillis = 280

@Composable
fun IntroStoryScreen(
    uiState: OnboardingUiState,
    onEvent: (OnboardingEvent) -> Unit,
    onFinishStory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentSlide = uiState.currentIntroSlide ?: return

    val animatedBackground by animateColorAsState(
        targetValue = currentSlide.backgroundColor,
        animationSpec = tween(durationMillis = SlideTransitionDurationMillis),
        label = currentSlide.type.name
    )
    val animatedGlow by animateColorAsState(
        targetValue = currentSlide.glowColor ?: Color.Transparent,
        animationSpec = tween(durationMillis = SlideTransitionDurationMillis),
        label = currentSlide.type.name
    )

    val glowPlacement = when (currentSlide.type) {
        IntroSlideType.FIVE_SECOND_PAUSE -> AmbientGlowPlacement.BOTTOM_LEFT
        IntroSlideType.TIME_RECLAIMED -> AmbientGlowPlacement.TOP_CENTER
        else -> AmbientGlowPlacement.BOTTOM_RIGHT
    }

    RidanAmbientBackground(
        backgroundColor = animatedBackground,
        glowColor = if (currentSlide.glowColor != null) animatedGlow else null,
        glowPlacement = glowPlacement,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = RidanDimensions.ScreenHorizontalPadding,
                    end = RidanDimensions.ScreenHorizontalPadding,
                    top = RidanDimensions.ScreenTopPadding,
                    bottom = RidanDimensions.ScreenBottomPadding
                )
        ) {
            RidanTopBar(
                trailing = RidanTopBarTrailing.Skip(onClick = onFinishStory)
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space12))

            RidanStepProgressBar(
                totalSteps = IntroSlidesSource.slides.size,
                currentStep = uiState.introSlideIndex + 1
            )

            BoxWithConstraints(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = maxHeight)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(modifier = Modifier.weight(1f))

                    AnimatedContent(
                        targetState = currentSlide,
                        transitionSpec = {
                            fadeIn(tween(SlideTransitionDurationMillis)) togetherWith
                                fadeOut(tween(SlideTransitionDurationMillis))
                        },
                        label = currentSlide.type.name
                    ) { slide ->
                        Column(modifier = Modifier.fillMaxWidth()) {
                            when (slide.type) {
                                IntroSlideType.AUTOPLAY_PROBLEM -> AutoplayLoopIllustration()
                                IntroSlideType.HOW_FEED_LOCKS_WORK -> FeedLockIllustration()
                                IntroSlideType.FIVE_SECOND_PAUSE -> FiveSecondPauseIllustration()
                                IntroSlideType.TIME_RECLAIMED -> ReclaimedProgressIllustration()
                                IntroSlideType.EARLY_UNLOCK_PENALTY -> EarlyPenaltyIllustration()
                            }

                            Spacer(modifier = Modifier.height(RidanDimensions.Space36))

                            Text(
                                text = stringResource(slide.titleRes),
                                style = RidanTheme.textStyles.Display,
                                color = RidanTheme.colors.ink
                            )

                            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

                            HighlightedSubtitleText(
                                fullText = stringResource(slide.subtitleRes),
                                highlightedPart = stringResource(slide.subtitleHighlightRes)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

            RidanBottomNavBar(
                primaryText = stringResource(R.string.action_next),
                onPrimaryClick = {
                    if (uiState.isLastIntroSlide) {
                        onFinishStory()
                    } else {
                        onEvent(OnboardingEvent.NextIntroSlide)
                    }
                },
                onBackClick = if (uiState.isFirstIntroSlide) {
                    null
                } else {
                    { onEvent(OnboardingEvent.PreviousIntroSlide) }
                }
            )
        }
    }
}
