package com.example.ui_search.filter_page

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.common.BackButton
import com.example.ui_search.mappers.toCustomFilters
import com.example.ui_search.parcelizemodel.UiCustomFilters
import com.example.ui_search.utils.MovieLazyColumn

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterResultScreen(
    modifier: Modifier = Modifier,
    viewModel: FilterResultViewModel = hiltViewModel(),
    filters: UiCustomFilters?,
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit
) {
    val movies = viewModel.movies.collectAsLazyPagingItems()

    LaunchedEffect(filters) {
        filters?.let {
            viewModel.filters.value = it.toCustomFilters()
            viewModel.getMoviesByFilters()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Результаты") },
                navigationIcon = {
                    BackButton(onBackClick = onBackClick)
                }
            )
        }
    ) { innerPadding ->
        MovieLazyColumn(
            modifier = modifier.padding(innerPadding),
            movies = movies,
            onMovieClick = onMovieClick,
            horizontal = true,
            textState = null
        )
    }
}