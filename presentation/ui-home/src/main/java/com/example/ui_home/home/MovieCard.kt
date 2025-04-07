package com.example.ui_home.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.domain.models.Movie

@Composable
fun MovieCard(movie: Movie, modifier: Modifier = Modifier, onMovieClick: (Int) -> Unit) {
    Card(
        modifier = modifier
            .clickable { onMovieClick(movie.kinopoiskId) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            GlideImageWithPreview(
                imageLink = movie.posterUrlPreview,
                contentDescription = movie.nameRu,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )

            Text(text = movie.nameRu ?: "Без названия", maxLines = 2, fontWeight = FontWeight.Bold)
            Text(text = movie.genres.firstOrNull()?.genre ?: "Без названия", maxLines = 1)
        }
    }
}

@Preview
@Composable
fun MovieCardPreview() {
    MovieCard(
        movie = Movie(
            kinopoiskId = 1,
            imdbId = "1",
            nameRu = "Фильм",
            nameEn = "Film",
            nameOriginal = "Original",
            countries = emptyList(),
            genres = emptyList(),
            ratingKinopoisk = 1.0,
            ratingImdb = 1.0,
            year = 2023,
            type = "Фильм",
            posterUrl = "",
            posterUrlPreview = ""
        ),
        onMovieClick = {}
    )
}