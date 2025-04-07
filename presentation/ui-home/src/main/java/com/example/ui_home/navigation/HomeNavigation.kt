package com.example.ui_home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navArgument
import com.example.ui_home.details.MovieDetailsScreen
import com.example.ui_home.home.HomeScreen

fun NavGraphBuilder.homeScreen(navController: NavHostController) {

    navigation(
        startDestination = Home.HOMESCREEN,
        route = Home.HOMEGRAPH
    ) {
        composable(
            route = Home.HOMESCREEN
        ) {
            HomeScreen(
                onMovieClick = { movieId -> navController.navigate(Home.MOVIEDETAILS + "/$movieId") },
                onCollectionClick = { collectionName -> navController.navigate(Home.MOVIECOLLECTION + "/$collectionName") }
            )
        }

        composable(
            route = Home.MOVIEDETAILS + "/{movieId}",
            arguments = listOf(
                navArgument("movieId") {
                    type = NavType.IntType
                }
            )
        ) {
            MovieDetailsScreen()
        }

        composable(
            route = Home.MOVIECOLLECTION + "/{collectionName}",
        ) {  }
    }
}

object Home {
    const val HOMEGRAPH = "homeGraph"
    const val HOMESCREEN = "homeScreen"
    const val MOVIEDETAILS = "movieDetails"
    const val MOVIECOLLECTION = "movieCollection"
}