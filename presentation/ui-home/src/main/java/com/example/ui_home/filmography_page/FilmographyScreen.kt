package com.example.ui_home.filmography_page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.common.MovieCard
import com.example.ui_home.utils.SingleSelectedChipGroupWithIndex

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmographyScreen(
    viewModel: FilmographyViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit
) {
    val movies = viewModel.filteredMovies.collectAsState().value
    val selectedFilter = viewModel.selectedFilter.collectAsState().value
    val chipCounts = viewModel.chipCount.collectAsState().value

    // Динамический список чипов (показываем только те роли, где есть фильмы)
    val chipLabels = FilmographyViewModel.ChipItem.entries.filter { chip ->
        (chipCounts[chip] ?: 0) > 0
    }.let { chips ->
        if (chips.contains(FilmographyViewModel.ChipItem.ACTOR)) chips
        else listOf(FilmographyViewModel.ChipItem.ACTOR) + chips
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Фильмография") },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            SingleSelectedChipGroupWithIndex(
                chipLabels = chipLabels,
                selectedFilter = selectedFilter,
                chipCounts = chipCounts,
            ) { chip ->
                viewModel.setFilter(chip)
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(movies) { movie ->
                    MovieCard(movie = movie, onMovieClick = onMovieClick, horizontal = true)
                }
            }
        }
    }
}
