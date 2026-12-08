package com.abhinav.ridanai.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.abhinav.ridanai.screens.story.IntroStoryScreen
import com.abhinav.ridanai.screens.story.WelcomeScreen
import com.abhinav.ridanai.state.OnboardingViewModel

@Composable
fun OnboardingNavGraph(
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val uiState by viewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.IntroStory,
        modifier = modifier
    ) {
        composable(Routes.IntroStory) {
            IntroStoryScreen(
                uiState = uiState,
                onEvent = viewModel::onEvent,
                onFinishStory = {
                    navController.navigate(Routes.Welcome) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.Welcome) {
            WelcomeScreen(
                onGetStartedClick = {
                    navController.navigate(Routes.FeedSelection) {
                        launchSingleTop = true
                    }
                },
                onLogInClick = {
                    navController.navigate(Routes.FeedSelection) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.FeedSelection) {
            SetupStepPreview(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
