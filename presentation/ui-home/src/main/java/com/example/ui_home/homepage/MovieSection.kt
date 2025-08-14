package com.example.ui_home.homepage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.example.common.MovieCard
import com.example.domain.models.Movie
import com.example.common.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import com.example.ui_home.utils.MovieError.NetworkError
import com.example.ui_home.utils.MovieError.ServerError

@Composable
fun MovieSection(
    modifier: Modifier = Modifier,
    name: String,
    movies: LazyPagingItems<Movie>,
    viewModel: HomeViewModel,
    onMovieClick: (Int) -> Unit,
    onCollectionClick: () -> Unit
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val itemWidth = (screenWidth / 2.5f).coerceAtMost(150.dp)
    val itemHeight = (itemWidth * 1.933f).coerceAtMost(290.dp)

    val previewItems = remember(movies.itemSnapshotList.items) {
        movies.itemSnapshotList.items.take(20)
    }

    val hasMore =
        movies.loadState.append is LoadState.NotLoading && !movies.loadState.append.endOfPaginationReached
    val showMoreButton = movies.itemCount > 20 || (movies.itemCount == 20 && hasMore)

    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = name,
                fontSize = 24.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.weight(1f))

            if (showMoreButton) {
                TextButton(onClick = onCollectionClick) {
                    Text(stringResource(R.string.all))
                }
            }
        }

        val itemModifier = Modifier
            .width(itemWidth)
            .height(itemHeight)

        LazyRow(
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(previewItems) { movie ->
                val isWatched by viewModel.isWatchedFlow(movie.kinopoiskId).collectAsState()

                MovieCard(
                    movie = movie.copy(isWatched = isWatched),
                    onMovieClick = onMovieClick,
                    modifier = itemModifier
                )
            }

            if (showMoreButton) {
                item {
                    Column(
                        modifier = itemModifier,
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        IconButton(onClick = onCollectionClick) {
                            Icon(
                                painterResource(R.drawable.baseline_arrow_circle_right_24),
                                contentDescription = stringResource(R.string.view_all),
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Text(
                            text = stringResource(R.string.view_all),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            if (movies.loadState.append is LoadState.Error) {
                val errorMessage = movies.loadState.append as LoadState.Error

                item {
                    ErrorBox(
                        errorMessage = when (errorMessage.error) {
                            is NetworkError -> stringResource(R.string.error_network)
                            is ServerError -> stringResource(R.string.error_server)
                            else -> stringResource(R.string.error_unknown)
                        },
                        onRetry = { movies.retry() }
                    )
                }
            }
        }
    }
}

@Composable
fun ErrorBox(errorMessage: String, onRetry: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 56.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = errorMessage)
            Button(onClick = onRetry) {
                Text(stringResource(R.string.retry_button))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonPreview() {
    Column(
        modifier = Modifier
            .height(280.dp)
            .width(150.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(onClick = { }) {
            Icon(
                painterResource(R.drawable.baseline_arrow_circle_right_24),
                contentDescription = "MoveTo", modifier = Modifier.fillMaxSize()
            )
        }
        Text(text = "View all", fontSize = 24.sp)
    }
}