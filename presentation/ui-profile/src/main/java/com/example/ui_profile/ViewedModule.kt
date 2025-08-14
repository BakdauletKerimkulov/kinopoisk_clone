package com.example.ui_profile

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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.example.common.HeaderText
import com.example.common.MovieCard
import com.example.common.R
import com.example.domain.models.Movie

@Composable
fun ViewedModule(
    modifier: Modifier = Modifier,
    text: String,
    movies: LazyPagingItems<Movie>,
    onMovieClick: (Int) -> Unit,
    onCollectionClick: () -> Unit,
    onDeleteViewedCollection: () -> Unit
) {
    val hasMore = movies.loadState.append != LoadState.NotLoading(endOfPaginationReached = true)
    val showMoreButton = movies.itemCount > 20 || hasMore

    Column(modifier = modifier) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HeaderText(text)

            Spacer(modifier = Modifier.weight(1f))

            if (showMoreButton) {
                TextButton(onClick = onCollectionClick) {
                    Text(stringResource(R.string.all))
                }
            }
        }

        if (movies.itemCount != 0) {

            val itemModifier = Modifier
                .width(150.dp)
                .height(290.dp)

            LazyRow(
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(movies.itemSnapshotList.items.take(20).size) { index ->
                    val movie = movies[index]
                    movie?.let { movie ->

                        MovieCard(
                            movie = movie,
                            onMovieClick = onMovieClick,
                            modifier = itemModifier
                        )
                    }
                }

                item {
                    Column(
                        modifier = itemModifier,
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        IconButton(onClick = onDeleteViewedCollection) {
                            Icon(
                                painterResource(R.drawable.delete_24px),
                                contentDescription = "MoveTo", modifier = Modifier.fillMaxSize()
                            )
                        }
                        Text(
                            text = "Очистить историю",
                            textAlign = TextAlign.Center,
                            modifier = Modifier.width(100.dp)
                        )
                    }
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Нет просмотренных фильмов",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(150.dp),
                    color = Color.Black.copy(alpha = 0.8f)
                )
            }
        }
    }
}