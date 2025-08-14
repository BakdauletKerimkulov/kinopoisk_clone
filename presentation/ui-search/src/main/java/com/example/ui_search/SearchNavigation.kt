package com.example.ui_search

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
import com.example.common.Search
import com.example.ui_search.filter_page.FilterResultScreen
import com.example.ui_search.filter_page.FilterScreen
import com.example.ui_search.parcelizemodel.UiCustomFilters
import com.example.ui_search.search_page.SearchScreen
import com.example.ui_search.search_page.SearchViewModel
import com.example.ui_search.genre_and_country_choose_page.ValueChooseScreen

@RequiresApi(Build.VERSION_CODES.O)
fun NavGraphBuilder.searchNavigation(navController: NavHostController) {
    navigation(
        startDestination = Search.SEARCH_SCREEN,
        route = Search.SEARCH_GRAPH
    ) {
        composable(
            route = Search.SEARCH_SCREEN
        ) {
            SearchScreen(
                onMovieClick = { movieId -> navController.navigate("${Home.MOVIE_DETAILS}/$movieId") },
                onFilterClick = { navController.navigate(Search.SEARCH_FILTER_SCREEN) }
            )
        }

        composable(
            route = Search.SEARCH_FILTER_SCREEN
        ) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry("searchFilterScreen")
            }
            val viewModel: SearchViewModel = hiltViewModel(parentEntry)

            FilterScreen(
                viewModel = viewModel,
                savedStateHandle = parentEntry.savedStateHandle,
                onBackClick = { navController.popBackStack() },
                onApplyClick = { filters ->
                    navController.currentBackStackEntry?.savedStateHandle["filters"] = filters
                    navController.navigate(Search.SEARCH_RESULT_SCREEN)
                },
                onFiltersClick = { argument -> navController.navigate("${Search.SEARCH_GENRE_COUNTRY_SCREEN}/$argument") }
            )
        }

        composable(
            route = Search.SEARCH_GENRE_COUNTRY_SCREEN + "/{argument}",
            arguments = listOf(navArgument("argument") { type = NavType.StringType })
        ) { backStackEntry ->
            val argument = backStackEntry.arguments?.getString("argument")

            argument?.let {
                ValueChooseScreen(
                    onBackClick = { navController.popBackStack() },
                    onItemSelected = { selectableItem ->
                        navController.previousBackStackEntry?.savedStateHandle?.set(
                            "selectedItem",
                            selectableItem
                        )
                    }
                )
            } ?: return@composable
        }

        composable(
            route = Search.SEARCH_RESULT_SCREEN
        ) {
            val filters = navController.previousBackStackEntry?.savedStateHandle?.get<UiCustomFilters>("filters")

            FilterResultScreen(
                filters = filters,
                onBackClick = { navController.popBackStack() },
                onMovieClick = { movieId -> navController.navigate("${Home.MOVIE_DETAILS}/$movieId") }
            )
        }
    }
}