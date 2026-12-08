package com.abhinav.ridanai

import androidx.compose.runtime.Composable
import com.abhinav.ridanai.navigation.OnboardingNavGraph
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanApp() {
    RidanTheme {
        OnboardingNavGraph()
    }
}
