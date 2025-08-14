package com.example.ui_home.staff_details_page

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.common.BackButton
import com.example.common.GlideImageWithPreview
import com.example.ui_home.film_page.modules.MovieListModule

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaffDetailsScreen(
    viewModel: StaffDetailsViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
    onFilmographyClick: () -> Unit
) {
    val person = viewModel.person.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    BackButton(onBackClick = onBackClick)
                }
            )
        }
    ) { innerPadding ->

        person?.let {
            it.onFailure { error ->
                Box(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = error.message ?: "Unknown error",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            it.onSuccess { details ->

                val bestMovies = viewModel.bestMovies.collectAsState().value
                val filmIds = viewModel.getFilmIds

                Column(
                    modifier = Modifier.padding(innerPadding),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp)
                    ) {
                        GlideImageWithPreview(
                            imageLink = details.posterUrl,
                            modifier = Modifier
                                .height(200.dp)
                                .width(150.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Column(
                            modifier = Modifier.padding(start = 16.dp)
                        ) {
                            Text(
                                text = details.nameRu ?: details.nameEn ?: "",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(text = details.profession ?: "")
                        }
                    }

                    MovieListModule(
                        headText = "Лучшее",
                        movieList = bestMovies,
                        modifier = Modifier.padding(horizontal = 16.dp),
                        onMovieClick = onMovieClick,
                        onSimilarClick = {}
                    )

                    if (details.profession?.contains("Актер") == true) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Фильмография",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(text = "${filmIds.size} фильма")
                            }

                            Spacer(modifier = Modifier.weight(1f))

                            TextButton(
                                onClick = onFilmographyClick
                            ) {
                                Text(text = "К списку >")
                            }
                        }
                    }
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun StaffPreview() {
    StaffDetailsScreen(
        onBackClick = {},
        onMovieClick = {},
        onFilmographyClick = {}
    )
}