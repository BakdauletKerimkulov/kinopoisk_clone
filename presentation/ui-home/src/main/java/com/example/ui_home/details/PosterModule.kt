package com.example.ui_home.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.palette.graphics.Palette
import com.example.domain.models.Country
import com.example.domain.models.Genre
import com.example.domain.models.MovieDetails

@Composable
fun PosterModule(movie: MovieDetails, modifier: Modifier = Modifier) {
    val genres = movie.genres.take(2).joinToString(", ") { it.genre }
    val country = movie.countries.getOrNull(0)?.country?.let { "$it," }
    val filmLength = movie.filmLength?.let { filmLengthFormat(it) }
    val ratingAge = movie.ratingAgeLimits?.let { ratingAgeFormat(it) } ?: ""
    val rating = movie.ratingKinopoisk?.let { "$it" } ?: ""
    val name = movie.nameRu ?: movie.nameOriginal ?: movie.nameEn ?: ""
    val year = movie.year?.let { "$it," }

    val colorPalette = remember {
        mutableStateOf<Palette?>(null)
    }

    val vibrantColor = colorPalette.value?.vibrantSwatch?.rgb ?: 0
    val mutedColor = colorPalette.value?.mutedSwatch?.rgb ?: 0
    val titleColor = colorPalette.value?.mutedSwatch?.titleTextColor?.let { Color(it) } ?: Color.Black

    val gradient = Brush.verticalGradient(
        listOf(
            Color(vibrantColor),
            Color(mutedColor)
        )
    )

    val movieDescription = """
        $rating $name
        $year $genres
        $country $filmLength $ratingAge
    """.trimIndent()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth().background(brush = gradient),
    ) {
        MyCoilImage(
            imageLink = movie.posterUrl,
            modifier = Modifier
                .height(300.dp)
                .width(200.dp)
        ) { palette ->
            colorPalette.value = palette
        }

        Text(
            text = movieDescription,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(vertical = 8.dp),
            style = TextStyle(),
            fontSize = 16.sp,
            color = titleColor
        )

        RowButtons(
            iconTint = titleColor
        ) { button ->
            when (button) {
                Buttons.LIKE -> {}
                Buttons.BOOKMARK -> {}
                Buttons.VIEWED -> {}
                Buttons.SHARE -> {}
                Buttons.MORE -> {}
            }
        }
    }
}

fun filmLengthFormat(filmLength: Int): String {
    val hours = filmLength / 60
    val minutes = filmLength % 60
    return if (hours > 0 && minutes == 0)
        "$hours ч,"
    else if (hours > 0)
        "$hours ч $minutes мин,"
    else
        "$minutes мин,"
}

fun ratingAgeFormat(ratingAge: String): String {
    val match = Regex("(\\d+)$").find(ratingAge)
    return match?.groupValues?.get(1)?.plus("+") ?: "-"
}

@Preview(showBackground = true)
@Composable
fun PosterModulePreview() {
    val movieDetails = MovieDetails(
        kinopoiskId = 0,
        kinopoiskHDId = null,
        imdbId = null,
        nameRu = "Название на русском",
        nameEn = "Name in English",
        nameOriginal = "Original Name",
        posterUrl = "https://via.placeholder.com/300x450.png?text=Poster",
        posterUrlPreview = "https://via.placeholder.com/100x150.png?text=Preview",
        coverUrl = null,
        logoUrl = null,
        reviewsCount = 0,
        ratingGoodReview = null,
        ratingGoodReviewVoteCount = null,
        ratingKinopoisk = 0.0,
        ratingKinopoiskVoteCount = 0,
        ratingImdb = 0.0,
        ratingImdbVoteCount = 0,
        ratingFilmCritics = null,
        ratingFilmCriticsVoteCount = null,
        ratingAwait = null,
        ratingAwaitCount = null,
        ratingRfCritics = null,
        ratingRfCriticsVoteCount = null,
        webUrl = "https://example.com",
        year = 2023,
        filmLength = 120,
        slogan = "Лучший фильм всех времён",
        description = "Описание фильма...",
        shortDescription = "Короткое описание.",
        editorAnnotation = null,
        isTicketsAvailable = false,
        productionStatus = "POST_PRODUCTION",
        type = "FILM",
        ratingMpaa = "PG-13",
        ratingAgeLimits = "age12",
        hasImax = false,
        has3D = false,
        lastSync = "2025-04-06T00:00:00.000Z",
        countries = listOf(Country("США")),
        genres = listOf(Genre("драма")),
        startYear = 2023,
        endYear = null,
        serial = false,
        shortFilm = false,
        completed = true
    )
    PosterModule(movie = movieDetails)
}