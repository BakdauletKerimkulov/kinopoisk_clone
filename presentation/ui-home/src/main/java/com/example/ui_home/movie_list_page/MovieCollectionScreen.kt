package com.example.ui_home.movie_list_page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.ui_home.homepage.HomeViewModel
import com.example.common.MovieCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieCollectionScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
    collectionName: String,
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit
) {
    val movies = viewModel.getMovieFlowByName(collectionName)?.collectAsLazyPagingItems()

    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(collectionName) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(innerPadding)
        ) {
            movies?.let {
                items(it.itemCount) { index ->
                    it[index]?.let { movie ->
                        MovieCard(
                            movie = movie,
                            onMovieClick = onMovieClick,
                            modifier = Modifier.height(280.dp).width(160.dp)
                        )
                    }
                }
            }
        }
    }
}