package com.example.onboarding

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.common.Home
import com.example.common.Onboarding
import com.example.domain.repository.PreferencesRepository

fun NavGraphBuilder.onboardingNavigation(
    navController: NavHostController,
    prefsRepository: PreferencesRepository
) {
    navigation(
        startDestination = Onboarding.ONBOARDING_SCREEN,
        route = Onboarding.ONBOARDING_GRAPH
    ) {
        composable(
            route = Onboarding.ONBOARDING_SCREEN
        ) {
            OnboardingScreen(
                prefsRepository = prefsRepository,
            ) {
                navController.navigate(Home.HOME_SCREEN) {
                    popUpTo(Onboarding.ONBOARDING_SCREEN) { inclusive = true }
                }
            }
        }
    }
}