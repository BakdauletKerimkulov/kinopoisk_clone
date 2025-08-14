package com.example.ui_search.utils

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.example.common.MovieCard
import com.example.domain.models.Movie

@Composable
fun MovieLazyColumn(
    modifier: Modifier = Modifier,
    movies: LazyPagingItems<Movie>,
    onMovieClick: (Int) -> Unit,
    textState: String?,
    horizontal: Boolean = false
) {
    LazyColumn(
        modifier = modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(movies.itemCount) { index ->
            movies[index]?.let { movie ->
                MovieCard(movie = movie, horizontal = horizontal, onMovieClick = onMovieClick)
            }
        }
    }

    movies.apply {
        when {
            loadState.refresh is LoadState.Loading -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (textState != null) {
                        if (textState.isNotBlank()) {
                            CircularProgressIndicator(
                                modifier = Modifier.align(Alignment.TopCenter)
                            )
                        }
                    } else {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.TopCenter)
                        )
                    }
                }
            }

            loadState.append is LoadState.Loading -> {
                if (textState != null && textState.isNotBlank()) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        LinearProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)
                        )
                    }
                }
            }

            loadState.refresh is LoadState.Error -> {
                val errorMessage = movies.loadState.refresh as LoadState.Error
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Ошибка: ${errorMessage.error.localizedMessage}")
                    Button(onClick = { movies.retry() }) {
                        Text("Повторить")
                    }
                }
            }

            loadState.append is LoadState.Error -> {
                val errorMessage = movies.loadState.append as LoadState.Error
                Text(text = "Ошибка: ${errorMessage.error.localizedMessage}")
            }

            loadState.refresh is LoadState.NotLoading && itemCount == 0 -> {
                if (textState != null && textState.isNotBlank() && textState.length >= 3) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .padding(top = 32.dp),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Text(
                            "К сожалению, по вашему запросу ничего не найдено",
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}