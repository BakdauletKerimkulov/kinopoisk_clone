package com.example.ui_home.film_page

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.common.BackButton
import com.example.common.FullScreenImageDialog
import com.example.domain.models.Movie
import com.example.domain.models.Similar
import com.example.ui_home.film_page.modules.DescriptionModule
import com.example.ui_home.film_page.modules.GalleryModule
import com.example.ui_home.film_page.modules.MovieListModule
import com.example.ui_home.film_page.modules.PosterModule
import com.example.ui_home.film_page.modules.SeasonModule
import com.example.ui_home.film_page.modules.StaffModule
import com.example.ui_home.film_page.movie_collections_bottom_sheet.MovieCollectionBottomSheet
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailsScreen(
    modifier: Modifier = Modifier,
    viewModel: MovieDetailsViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
    onSimilarClick: () -> Unit,
    onImageListClick: (Int) -> Unit,
    onStaffMoreClick: (String) -> Unit,
    onSeasonClick: () -> Unit,
    onStaffClick: (Int) -> Unit
) {
    val movie by viewModel.movieDetails.collectAsState()

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    var showImage by remember { mutableStateOf(false) }
    var currentImage by remember { mutableStateOf("") }
    var showBottomSheet by viewModel.isCollectionBottomSheetOpen

    if (showImage) {
        FullScreenImageDialog(
            imageLink = currentImage,
            onDismiss = { showImage = false }
        )
    }

    BackHandler(enabled = true) {
        onBackClick()
    }

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    BackButton(onBackClick = onBackClick)
                },
                title = { },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { innerPadding ->

        movie?.let {
            it.onFailure { error ->
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        when (error) {

                            is UnknownHostException -> {
                                ErrorText("Отсутствует подключение к интернету. Проверьте соединение и попробуйте снова")
                            }

                            is SocketTimeoutException -> {
                                ErrorText("Сервер не отвечает. Проверьте соединение и попробуйте снова")
                            }

                            is IOException -> {
                                ErrorText("Проблема с сетью. Попробуйте позже")
                            }

                            else -> {
                                when (error.message) {
                                    "Movie not found" -> {
                                        ErrorText("Фильм не найден")
                                    }

                                    "Request limit exceeded" -> {
                                        ErrorText("Кажется вы превысили лимит запросов. Попробуйте сменить ключ")
                                    }

                                    else -> {
                                        ErrorText(error.message.toString())
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(onClick = { viewModel.retryLoadMovie() }) {
                            Text("Повторить попытку")
                        }
                    }
                }
            }

            it.onSuccess { details ->
                val similar = viewModel.similar.value
                val actors by viewModel.actors.collectAsState()
                val staff by viewModel.staff.collectAsState()

                if (showBottomSheet) {
                    MovieCollectionBottomSheet(
                        onDismiss = { showBottomSheet = it },
                        movie = details
                    )
                }

                LazyColumn(
                    modifier = modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    contentPadding = PaddingValues(bottom = 200.dp)
                ) {
                    item(key = "poster") {
                        PosterModule(
                            movie = details,
                            modifier = Modifier.padding(top = innerPadding.calculateTopPadding()),
                            viewModel = viewModel,
                            onImageClick = { showImage = true; currentImage = it },
                            onBottomShitClick = { state -> showBottomSheet = state }
                        )
                    }

                    item(key = "description") {
                        DescriptionModule(
                            shortDescription = details.shortDescription,
                            description = details.description,
                            modifier = Modifier.padding(horizontal = 16.dp),
                        )
                    }

                    item(key = "seasons") {
                        if (details.serial == true) {
                            val seasonCount by viewModel.seasonCount.collectAsState(initial = 0)
                            val episodesCount by viewModel.episodeCount.collectAsState(initial = 0)

                            SeasonModule(
                                seasonCount = seasonCount,
                                episodesCount = episodesCount,
                                modifier = Modifier.padding(horizontal = 16.dp),
                                onSeasonClick = onSeasonClick
                            )
                        }
                    }

                    if (actors.isNotEmpty()) {
                        item(key = "actors") {
                            StaffModule(
                                headText = "В фильме снимались",
                                staff = actors,
                                modifier = Modifier.padding(horizontal = 16.dp),
                                onItemClick = { staffId -> onStaffClick(staffId) },
                                onMoreClick = onStaffMoreClick
                            )
                        }
                    }

                    if (staff.isNotEmpty()) {
                        item(key = "staff") {
                            StaffModule(
                                headText = "Над фильмом работали",
                                staff = staff.distinctBy { it.nameRu ?: it.nameEn },
                                modifier = Modifier.padding(horizontal = 16.dp),
                                onItemClick = { staffId -> onStaffClick(staffId) },
                                onMoreClick = onStaffMoreClick
                            )
                        }
                    }

                    item {
                        val imageState = viewModel.images.collectAsLazyPagingItems()

                        GalleryModule(
                            headText = "Галерея",
                            images = imageState,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            onGalleryClick = { onImageListClick(details.kinopoiskId) },
                            onImageClick = { showImage = true; currentImage = it }
                        )

                    }

                    item(key = "similars") {
                        if (similar.isNotEmpty()) {
                            MovieListModule(
                                headText = "Похожие фильмы",
                                movieList = similar.map { it.toMovie() },
                                modifier = Modifier.padding(horizontal = 16.dp),
                                onMovieClick = { movieId -> onMovieClick(movieId) },
                                onSimilarClick = onSimilarClick
                            )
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
}

fun Similar.toMovie(): Movie {
    return Movie(
        kinopoiskId = this.filmId,
        imdbId = null,
        nameRu = this.nameRu,
        nameEn = this.nameEn,
        nameOriginal = this.nameOriginal,
        countries = emptyList(),
        genres = emptyList(),
        ratingKinopoisk = null,
        ratingImdb = null,
        year = 0,
        type = null,
        posterUrl = this.posterUrl,
        posterUrlPreview = this.posterUrlPreview
    )
}

@Composable
fun ErrorText(
    text: String
) {
    Text(text = text, textAlign = TextAlign.Center)
}