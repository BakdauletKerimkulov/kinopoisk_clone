package com.example.ui_profile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.example.common.Home
import com.example.common.Profile

fun NavGraphBuilder.profileNavigation(navController: NavHostController) {
    navigation(
        startDestination = Profile.PROFILE_SCREEN,
        route = Profile.PROFILE_GRAPH
    ) {
        composable(
            route = Profile.PROFILE_SCREEN
        ) {
            ProfileScreen(
                onMovieClick = { movieId -> navController.navigate(Home.MOVIE_DETAILS + "/$movieId") },
                onCollectionClick = { navController.navigate(Profile.COLLECTION_SCREEN) }
            )
        }

        composable(
            route = Profile.COLLECTION_SCREEN
        ) {
            CollectionScreen(
                onBackClick = { navController.popBackStack() },
                onMovieClick = { movieId -> navController.navigate(Home.MOVIE_DETAILS + "/$movieId") },
                collectionName = "Просмотрено"
            )
        }
    }
}