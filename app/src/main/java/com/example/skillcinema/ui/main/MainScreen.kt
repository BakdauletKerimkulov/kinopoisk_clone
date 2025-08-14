package com.example.skillcinema.ui.main

import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.common.Home
import com.example.common.Onboarding
import com.example.common.Profile
import com.example.ui_home.navigation.homeNavigation
import com.example.common.Search
import com.example.data.repository.PreferencesRepositoryImpl
import com.example.domain.repository.PreferencesRepository
import com.example.onboarding.onboardingNavigation
import com.example.ui_profile.profileNavigation
import com.example.ui_search.searchNavigation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainScreen(
    prefsRepository: PreferencesRepository = hiltViewModel<MainViewModel>().preferencesRepository
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Список главных экранов, для которых показываем BottomNavBar
    val mainScreens = listOf(
        Home.HOME_SCREEN,
        Search.SEARCH_SCREEN,
        Profile.PROFILE_SCREEN
    )

    // Показываем bottomBar только если текущий маршрут — один из главных экранов
    val showBottomBar = currentRoute in mainScreens

    //Определяем начальный маршрут на основе isOnboardingShown
    val startDestination = if (prefsRepository.isOnboardingShown()) {
        Home.HOME_GRAPH
    } else {
        Onboarding.ONBOARDING_GRAPH
    }

    BackHandler(enabled = true) {
        val currentGraphRoute = navController.currentDestination?.parent?.route
        if (currentGraphRoute != Home.HOME_GRAPH) {
            navController.navigate(Home.HOME_GRAPH) {
                popUpTo(navController.graph.startDestinationId) { inclusive = false }
                launchSingleTop = true
            }
        } else {
            navController.popBackStack()
        }
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar)
                BottomNavBar(navController)
        }
    ) { innerPadding ->
        val mod = Modifier.padding(innerPadding)
        NavHost(
            navController = navController,
            startDestination = startDestination, // Используем динамический startDestination
            modifier = Modifier.padding(),
        ) {
            homeNavigation(navController)
            searchNavigation(navController)
            profileNavigation(navController)

            onboardingNavigation(navController, prefsRepository)
        }
    }
}

@HiltViewModel
class MainViewModel @Inject constructor(
    val preferencesRepository: PreferencesRepository
) : ViewModel()