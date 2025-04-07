package com.example.ui_home.details

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun MovieDetailsScreen(
    modifier: Modifier = Modifier,
    viewModel: MovieDetailsViewModel = hiltViewModel()
) {
    val movie by viewModel.movieDetails.collectAsState()
    val images = viewModel.loadImages().collectAsLazyPagingItems()

    val season = viewModel.season.value
    val similar = viewModel.similars.value

    movie?.let {
        it.onFailure { error ->
            Box(modifier = Modifier.fillMaxSize()) {
                Text(
                    text = error.localizedMessage ?: "Unknown error",
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }

        it.onSuccess { details ->
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                LazyColumn(modifier = modifier) {
                    item {
                        PosterModule(details)
                    }
                }
            }
        }
    } ?: Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Loading")
            CircularProgressIndicator()
        }
    }
}