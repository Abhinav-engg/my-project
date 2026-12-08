package com.abhinav.ridanai.navigation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.abhinav.ridanai.screens.setup.AccessibilityConsentScreen
import com.abhinav.ridanai.screens.setup.FeedSelectionScreen
import com.abhinav.ridanai.screens.setup.GuardPermissionsScreen
import com.abhinav.ridanai.screens.setup.OnboardingDoneScreen
import com.abhinav.ridanai.screens.setup.ReasonAndLimitScreen
import com.abhinav.ridanai.screens.setup.StakesScreen
import com.abhinav.ridanai.screens.setup.UsageAccessScreen
import com.abhinav.ridanai.screens.story.IntroStoryScreen
import com.abhinav.ridanai.screens.story.WelcomeScreen
import com.abhinav.ridanai.state.OnboardingEvent
import com.abhinav.ridanai.state.OnboardingViewModel

private const val NavTransitionMillis = 320
private const val SlideOffsetDivisor = 4

@Composable
fun OnboardingNavGraph(
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val uiState by viewModel.uiState.collectAsState()

    val navigateForward: (String) -> Unit = { route ->
        val isResumed = navController.currentBackStackEntry
            ?.lifecycle
            ?.currentState
            ?.isAtLeast(Lifecycle.State.RESUMED) == true
        if (isResumed && navController.currentDestination?.route != route) {
            navController.navigate(route) {
                launchSingleTop = true
            }
        }
    }

    val navigateBack: () -> Unit = {
        val isResumed = navController.currentBackStackEntry
            ?.lifecycle
            ?.currentState
            ?.isAtLeast(Lifecycle.State.RESUMED) == true
        if (isResumed && navController.previousBackStackEntry != null) {
            navController.popBackStack()
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.IntroStory,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { width -> width / SlideOffsetDivisor },
                animationSpec = tween(NavTransitionMillis, easing = FastOutSlowInEasing)
            ) + fadeIn(tween(NavTransitionMillis))
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { width -> -width / SlideOffsetDivisor },
                animationSpec = tween(NavTransitionMillis, easing = FastOutSlowInEasing)
            ) + fadeOut(tween(NavTransitionMillis))
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { width -> -width / SlideOffsetDivisor },
                animationSpec = tween(NavTransitionMillis, easing = FastOutSlowInEasing)
            ) + fadeIn(tween(NavTransitionMillis))
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { width -> width / SlideOffsetDivisor },
                animationSpec = tween(NavTransitionMillis, easing = FastOutSlowInEasing)
            ) + fadeOut(tween(NavTransitionMillis))
        },
        modifier = modifier
    ) {
        composable(Routes.IntroStory) {
            IntroStoryScreen(
                uiState = uiState,
                onEvent = viewModel::onEvent,
                onFinishStory = { navigateForward(Routes.Welcome) }
            )
        }

        composable(Routes.Welcome) {
            WelcomeScreen(
                onGetStartedClick = { navigateForward(Routes.FeedSelection) },
                onLogInClick = { navigateForward(Routes.FeedSelection) }
            )
        }

        composable(Routes.FeedSelection) {
            FeedSelectionScreen(
                uiState = uiState,
                onEvent = viewModel::onEvent,
                onBackClick = navigateBack,
                onContinueClick = { navigateForward(Routes.UsageAccess) }
            )
        }

        composable(Routes.UsageAccess) {
            UsageAccessScreen(
                uiState = uiState,
                onEvent = viewModel::onEvent,
                onBackClick = navigateBack,
                onContinueClick = { navigateForward(Routes.ReasonAndLimit) }
            )
        }

        composable(Routes.ReasonAndLimit) {
            ReasonAndLimitScreen(
                uiState = uiState,
                onEvent = viewModel::onEvent,
                onBackClick = navigateBack,
                onContinueClick = { navigateForward(Routes.Stakes) }
            )
        }

        composable(Routes.Stakes) {
            StakesScreen(
                uiState = uiState,
                onEvent = viewModel::onEvent,
                onBackClick = navigateBack,
                onContinueClick = { navigateForward(Routes.GuardPermissions) }
            )
        }

        composable(Routes.GuardPermissions) {
            GuardPermissionsScreen(
                uiState = uiState,
                onEvent = viewModel::onEvent,
                onOpenAccessibilityConsent = { navigateForward(Routes.AccessibilityConsent) },
                onBackClick = navigateBack,
                onContinueClick = { navigateForward(Routes.Done) }
            )
        }

        composable(Routes.AccessibilityConsent) {
            AccessibilityConsentScreen(
                onBackClick = navigateBack,
                onConsentConfirmed = navigateBack
            )
        }

        composable(Routes.Done) {
            OnboardingDoneScreen(
                uiState = uiState,
                onRestartClick = {
                    val isResumed = navController.currentBackStackEntry
                        ?.lifecycle
                        ?.currentState
                        ?.isAtLeast(Lifecycle.State.RESUMED) == true
                    if (isResumed) {
                        viewModel.onEvent(OnboardingEvent.ResetIntroStory)
                        navController.navigate(Routes.IntroStory) {
                            popUpTo(Routes.IntroStory) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
    }
}
