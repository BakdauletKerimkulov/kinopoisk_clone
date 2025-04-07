package com.example.ui_home.home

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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.domain.models.Movie
import com.example.ui_home.R
import kotlinx.coroutines.flow.Flow

@Composable
fun MovieSection(
    modifier: Modifier = Modifier,
    name: String,
    data: Flow<PagingData<Movie>>,
    onMovieClick: (Int) -> Unit,
    onCollectionClick: () -> Unit
) {
    val movies = data.collectAsLazyPagingItems()

    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = name, fontSize = 24.sp, modifier = Modifier.padding(start = 16.dp))
            Spacer(modifier = Modifier.weight(1f))

            if (movies.itemCount > minOf(20, movies.itemCount)) {
                TextButton(onClick = onCollectionClick) {
                    Text("Все")
                }
            }
        }

        val itemModifier = Modifier
            .width(150.dp)
            .height(280.dp)

        LazyRow(
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(movies.itemSnapshotList.items.take(20).size) { index ->
                movies[index]?.let { movie ->
                    MovieCard(movie = movie, onMovieClick = onMovieClick, modifier = itemModifier)
                }
            }

            item {
                if (movies.itemCount > minOf(20, movies.itemCount)) {
                    Column(
                        modifier = itemModifier,
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        IconButton(onClick = onCollectionClick) {
                            Icon(
                                painterResource(R.drawable.baseline_arrow_circle_right_24),
                                contentDescription = "MoveTo", modifier = Modifier.fillMaxSize()
                            )
                        }
                        Text(text = "View all", fontSize = 24.sp)
                    }
                }
            }

            movies.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        top = 50.dp,
                                        bottom = 50.dp
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.height(30.dp)
                                )
                            }
                        }
                    }

                    loadState.append is LoadState.Loading -> {

                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(bottom = 56.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(modifier = Modifier.height(30.dp))
                            }
                        }
                    }

                    loadState.refresh is LoadState.Error -> {
                        val errorMessage = movies.loadState.refresh as LoadState.Error
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 56.dp),
                                contentAlignment = Alignment.BottomCenter
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    val errorText =
                                        if (errorMessage.error.localizedMessage!!
                                                .contains("404")
                                        ) "Movie not Found"
                                        else
                                            errorMessage.error.localizedMessage
                                    Text(errorText)
                                    /* Button(onClick = { retry() }) {
                                         Text(text = "Try Again")
                                     }*/
                                }
                            }
                        }
                    }

                    loadState.append is LoadState.Error -> {
                        val errorMessage = movies.loadState.append as LoadState.Error

                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 56.dp),
                                contentAlignment = Alignment.BottomCenter
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(text = errorMessage.error.localizedMessage!!)
                                    Button(onClick = { retry() }) {
                                        Text(text = "Try Again")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun MovieSectionPreview() {
//    MovieSection(name = "Премьеры", data = flowOf(PagingData.empty()), onCollectionClick = {}, onMovieClick = {})
//}

@Preview(showBackground = true)
@Composable
fun ButtonPreview() {

    Column(
        modifier = Modifier.height(280.dp).width(150.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(onClick = { }) {
            Icon(
                painterResource(R.drawable.baseline_arrow_circle_right_24),
                contentDescription = "MoveTo", modifier = Modifier.fillMaxSize()
            )
        }
        Text(text = "View all", fontSize = 24.sp)
    }
}