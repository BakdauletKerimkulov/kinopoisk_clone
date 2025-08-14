package com.example.ui_home.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navArgument
import com.example.common.Home
import com.example.ui_home.filmography_page.FilmographyScreen
import com.example.ui_home.staff_details_page.StaffDetailsScreen
import com.example.ui_home.film_page.MovieDetailsScreen
import com.example.ui_home.film_page.MovieDetailsViewModel
import com.example.ui_home.similar_page.SimilarsScreen
import com.example.ui_home.gallery_list_page.GalleryListScreen
import com.example.ui_home.homepage.HomeScreen
import com.example.ui_home.homepage.HomeViewModel
import com.example.ui_home.movie_list_page.MovieCollectionScreen
import com.example.ui_home.season_page.SeasonScreen
import com.example.ui_home.staff_list_screen.StaffListScreen

@RequiresApi(Build.VERSION_CODES.O)
fun NavGraphBuilder.homeNavigation(navController: NavHostController) {

    navigation(
        startDestination = Home.HOME_SCREEN,
        route = Home.HOME_GRAPH
    ) {
        composable(
            route = Home.HOME_SCREEN
        ) { navBackStackEntry ->
            val parentEntry = remember(navBackStackEntry) {
                navController.getBackStackEntry(Home.HOME_SCREEN)
            }
            val viewModel: HomeViewModel = hiltViewModel(parentEntry)
            HomeScreen(
                viewModel = viewModel,
                onMovieClick = { movieId -> navController.navigate(Home.MOVIE_DETAILS + "/$movieId") },
                onCollectionClick = { collectionName ->
                    navController.navigate(Home.MOVIE_COLLECTION + "/$collectionName")
                }
            )
        }

        composable(
            route = Home.MOVIE_DETAILS + "/{movieId}",
            arguments = listOf(
                navArgument("movieId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId")
            movieId?.let {
                MovieDetailsScreen(
                    onBackClick = { navController.popBackStack() },
                    onMovieClick = { movieId -> navController.navigate(Home.MOVIE_DETAILS + "/$movieId") },
                    onSimilarClick = { navController.navigate(Home.SIMILAR + "/$movieId") },
                    onImageListClick = { navController.navigate((Home.IMAGES + "/$movieId")) },
                    onStaffMoreClick = { navController.navigate(Home.STAFF_LIST + "/$it") },
                    onSeasonClick = { navController.navigate(Home.SEASON_LIST) }
                ) { staffId ->
                    navController.navigate(Home.STAFF_DETAILS + "/$staffId")
                }
            } ?: return@composable
        }

        composable(
            route = Home.MOVIE_COLLECTION + "/{collectionName}",
        ) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Home.HOME_SCREEN)
            }
            val viewModel: HomeViewModel = hiltViewModel(parentEntry)
            val collectionName = backStackEntry.arguments?.getString("collectionName")
            collectionName?.let {
                MovieCollectionScreen(
                    viewModel = viewModel,
                    collectionName = it,
                    onBackClick = { navController.popBackStack() }
                ) { movieId -> navController.navigate(Home.MOVIE_DETAILS + "/$movieId") }
            } ?: return@composable
        }

        composable(
            route = Home.STAFF_DETAILS + "/{staffId}",
            arguments = listOf(
                navArgument("staffId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val staffId = backStackEntry.arguments?.getInt("staffId")
            staffId?.let {
                StaffDetailsScreen(
                    onBackClick = { navController.popBackStack() },
                    onMovieClick = { movieId -> navController.navigate(Home.MOVIE_DETAILS + "/$movieId") },
                    onFilmographyClick = { navController.navigate(Home.STAFF_FILMOGRAPHY + "/$staffId") }
                )
            } ?: return@composable
        }

        composable(
            route = Home.STAFF_FILMOGRAPHY + "/{staffId}",
            arguments = listOf(
                navArgument("staffId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val staffId = backStackEntry.arguments?.getInt("staffId")
            staffId?.let {
                FilmographyScreen(
                    onBackClick = { navController.popBackStack() },
                    onMovieClick = { movieId -> navController.navigate(Home.MOVIE_DETAILS + "/$movieId") }
                )
            } ?: return@composable
        }

        composable(
            route = Home.SIMILAR + "/{movieId}",
            arguments = listOf(
                navArgument("movieId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId")
            movieId?.let {
                SimilarsScreen(
                    onBackClick = { navController.popBackStack() },
                    onMovieClick = { movieId -> navController.navigate(Home.MOVIE_DETAILS + "/$movieId") }
                )
            } ?: return@composable
        }

        composable(
            route = Home.IMAGES + "/{movieId}",
            arguments = listOf(
                navArgument("movieId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId")
            movieId?.let {
                GalleryListScreen(
                    onBackClick = { navController.popBackStack() }
                )
            } ?: return@composable
        }

        composable(
            route = Home.STAFF_LIST + "/{staffType}",
            arguments = listOf(
                navArgument("staffType") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Home.MOVIE_DETAILS + "/{movieId}")
            }
            val viewModel: MovieDetailsViewModel = hiltViewModel(parentEntry)
            val staffType = backStackEntry.arguments?.getString("staffType")
            staffType?.let {
                StaffListScreen (
                    viewModel = viewModel,
                    titleText = it,
                    onBackClick = { navController.popBackStack() },
                    onStaffClick = { staffId -> navController.navigate(Home.STAFF_DETAILS + "/$staffId") }
                )
            } ?: return@composable
        }

        composable(
            route = Home.SEASON_LIST
        ) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Home.MOVIE_DETAILS + "/{movieId}")
            }
            val viewModel: MovieDetailsViewModel = hiltViewModel(parentEntry)

            SeasonScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}