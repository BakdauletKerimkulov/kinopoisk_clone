package com.example.skillcinema

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.ui_home.navigation.Home
import com.example.ui_home.navigation.homeScreen

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Список главных экранов, для которых показываем BottomNavBar
    val mainScreens = listOf(
        Home.HOMESCREEN,
        Search.SEARCHSCREEN,
        Profile.PROFILESCREEN
    )

    // Показываем bottomBar только если текущий маршрут — один из главных экранов
    val showBottomBar = currentRoute in mainScreens

    BackHandler(enabled = true) {
        val currentGraphRoute = navController.currentDestination?.parent?.route
        if (currentGraphRoute != Home.HOMEGRAPH) {
            navController.navigate(Home.HOMEGRAPH) {
                popUpTo(navController.graph.startDestinationId) { inclusive = false }
                launchSingleTop = true
            }
        } else {
            navController.popBackStack()
        }
    }

    Scaffold(
        modifier = Modifier
        .statusBarsPadding()
        .navigationBarsPadding(),
        bottomBar = {
            if (showBottomBar)
                BottomNavBar(navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Home.HOMEGRAPH,
            modifier = Modifier.padding(innerPadding)
        ) {
            homeScreen(navController)
            searchScreen(navController)
            profileScreen(navController)
        }
    }
}

fun NavGraphBuilder.searchScreen(navController: NavHostController) {
    navigation(
        startDestination = Search.SEARCHSCREEN,
        route = Search.SEARCHGRAPH
    ) {
        composable(
            route = Search.SEARCHSCREEN
        ) {
            SearchScreen()
        }
    }
}

fun NavGraphBuilder.profileScreen(navController: NavHostController) {
    navigation(
        startDestination = Profile.PROFILESCREEN,
        route = Profile.PROFILEGRAPH
    ) {
        composable(
            route = Profile.PROFILESCREEN
        ) {
            ProfileScreen()
        }
    }
}

@Composable
fun SearchScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        Text("searchScreen", fontSize = 24.sp, modifier = Modifier.padding(100.dp))
    }
}

@Composable
fun ProfileScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        Text("profileScreen", fontSize = 24.sp, modifier = Modifier.padding(100.dp))
    }
}