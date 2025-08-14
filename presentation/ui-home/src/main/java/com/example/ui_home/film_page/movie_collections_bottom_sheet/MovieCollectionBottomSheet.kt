package com.example.ui_home.film_page.movie_collections_bottom_sheet

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.common.MovieCard
import com.example.common.R
import com.example.domain.models.Movie
import com.example.domain.models.MovieDetails
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import com.example.common.CollectionNameChangeDialog
import com.example.domain.models.UserCollection
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieCollectionBottomSheet(
    modifier: Modifier = Modifier,
    onDismiss: (Boolean) -> Unit,
    movie: MovieDetails,
    viewModel: MovieCollectionsViewModel = hiltViewModel()
) {
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    val movieCollections by viewModel.movieCollections.collectAsState()
    val context = LocalContext.current

    var showDialog by remember { mutableStateOf(false) }

    val rowModifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 8.dp, bottom = 8.dp)

    if (showDialog) {
        CollectionNameChangeDialog(
            onDismiss = { showDialog = false },
            onConfirm = { name ->
                scope.launch {
                    viewModel.addCollection(name)
                }
            }
        )
    }

    ModalBottomSheet(
        onDismissRequest = { onDismiss(false) },
        sheetState = sheetState
    ) {
        LazyColumn(modifier = modifier.fillMaxWidth()) {
            item {
                MovieCard(
                    movie = movie.toMovie(),
                    horizontal = true,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                )
            }

            item {
                HorizontalDivider()
            }

            item {
                MyRow(
                    text = "Добавить в коллекцию",
                    painter = painterResource(id = R.drawable.create_new_folder_24px),
                )
            }

            item {
                HorizontalDivider()
            }

            items(movieCollections.size) { index ->
                val collection = movieCollections[index]

                val isInCollection by viewModel.movieInCollection(collection.id, movie.kinopoiskId)
                    .collectAsState(initial = false)

                CollectionRow(
                    modifier = rowModifier.padding(start = 16.dp),
                    item = collection,
                    isMovieInCollection = isInCollection,
                    onCheckedChange = { isChecked ->
                        scope.launch {
                            if (isChecked) {
                                viewModel.addMovieToCollection(
                                    movie.kinopoiskId,
                                    collection.id,
                                    movie.toMovie()
                                )
                                Toast.makeText(
                                    context,
                                    "Фильм добавлен в коллекцию",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                viewModel.removeMovieFromCollection(
                                    movie.kinopoiskId,
                                    collection.id
                                )
                                Toast.makeText(
                                    context,
                                    "Фильм удален из коллекции",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }
                )

                HorizontalDivider()
            }

            item {
                MyRow(
                    text = "Создать свою коллекцию",
                    imageVector = Icons.Default.Add,
                    onClick = { showDialog = true }
                )
            }

            item {
                Spacer(modifier = Modifier.padding(bottom = 32.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MyRow(
    modifier: Modifier = Modifier,
    text: String,
    painter: Painter
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 32.dp, end = 32.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painter,
            contentDescription = null
        )

        Spacer(modifier = Modifier.padding(16.dp))

        Text(text, textAlign = TextAlign.Center)
    }
}

@Composable
private fun MyRow(
    modifier: Modifier = Modifier,
    text: String,
    imageVector: ImageVector,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(start = 32.dp, end = 32.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = null
        )

        Spacer(modifier = Modifier.padding(16.dp))

        Text(text, textAlign = TextAlign.Center)
    }
}

@Composable
fun CollectionRow(
    modifier: Modifier = Modifier,
    item: UserCollection,
    isMovieInCollection: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = isMovieInCollection,
            onCheckedChange = { isChecked ->
                onCheckedChange(isChecked)
            }
        )

        Spacer(modifier = Modifier.padding(16.dp))

        Text(item.collectionName, maxLines = 1, overflow = TextOverflow.Ellipsis)

        Spacer(modifier = Modifier.weight(1f))

        Text(item.movieCount.toString())
    }
}

@Preview(showBackground = true)
@Composable
fun MovieCollectionBottomSheetPreview() {
    MovieCollectionBottomSheet(
        onDismiss = {},
        movie = MovieDetails(
            kinopoiskId = 21321,
            posterUrl = "",
            posterUrlPreview = "",
            reviewsCount = 0,
            webUrl = "",
            isTicketsAvailable = false,
            type = "",
            lastSync = "",
            countries = emptyList(),
            genres = emptyList(),
            ratingKinopoisk = 0.0,
            kinopoiskHDId = TODO(),
            imdbId = TODO(),
            nameRu = TODO(),
            nameEn = TODO(),
            nameOriginal = TODO(),
            coverUrl = TODO(),
            logoUrl = TODO(),
            ratingGoodReview = TODO(),
            ratingGoodReviewVoteCount = TODO(),
            ratingKinopoiskVoteCount = TODO(),
            ratingImdb = TODO(),
            ratingImdbVoteCount = TODO(),
            ratingFilmCritics = TODO(),
            ratingFilmCriticsVoteCount = TODO(),
            ratingAwait = TODO(),
            ratingAwaitCount = TODO(),
            ratingRfCritics = TODO(),
            ratingRfCriticsVoteCount = TODO(),
            year = TODO(),
            filmLength = TODO(),
            slogan = TODO(),
            description = TODO(),
            shortDescription = TODO(),
            editorAnnotation = TODO(),
            productionStatus = TODO(),
            ratingMpaa = TODO(),
            ratingAgeLimits = TODO(),
            hasImax = TODO(),
            has3D = TODO(),
            startYear = TODO(),
            endYear = TODO(),
            serial = TODO(),
            shortFilm = TODO(),
            completed = TODO(),
        )
    )
}

fun MovieDetails.toMovie(): Movie {
    return Movie(
        kinopoiskId = kinopoiskId,
        posterUrl = posterUrl,
        posterUrlPreview = posterUrlPreview,
        nameRu = nameRu,
        nameEn = nameEn,
        year = year,
        genres = genres,
        countries = countries,
        nameOriginal = nameOriginal,
        ratingKinopoisk = ratingKinopoisk,
        ratingImdb = ratingImdb,
        type = type,
        imdbId = imdbId
    )
}