package com.example.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.models.Movie

@Composable
fun MovieCard(
    movie: Movie,
    modifier: Modifier = Modifier,
    horizontal: Boolean = false,
    onMovieClick: (Int) -> Unit = {}
) {
    val cardModifier = modifier.clickable { onMovieClick(movie.kinopoiskId) }
    val elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)

    if (horizontal) {
        Card(
            modifier = cardModifier.height(180.dp).fillMaxWidth(),
            elevation = elevation
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.width(140.dp).clip(RoundedCornerShape(8.dp))) {
                    GlideImageWithPreview(
                        imageLink = movie.posterUrlPreview,
                        contentDescription = movie.nameRu,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    )

                    val ratingText = movie.ratingKinopoisk ?: movie.ratingImdb

                    val textModifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                        .background(Color(0xFF1E90FF), shape = RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp)

                    ratingText?.let {
                        if (ratingText > 0) {
                            Text(
                                text = it.toString(),
                                modifier = textModifier,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(text = movie.nameRu ?: movie.nameEn ?: movie.nameOriginal ?: "Неивзестно", fontWeight = FontWeight.Bold, maxLines = 2)
                    Text(text = "${movie.year}, ${movie.genres.firstOrNull()?.genre ?: ""}", maxLines = 1)
                }
            }
        }
    } else {
        Card(
            modifier = cardModifier,
            elevation = elevation
        ) {
            Column {
                Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))) {
                    GlideImageWithPreview(
                        imageLink = movie.posterUrlPreview,
                        contentDescription = movie.nameRu,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    )

                    val ratingText = movie.ratingKinopoisk ?: movie.ratingImdb

                    val textModifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .background(Color(0xFF1E90FF), shape = RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp)

                    ratingText?.let {
                        Text(
                            text = it.toString(),
                            modifier = textModifier,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }

                    if (movie.isWatched) {
                        Icon(
                            painter = painterResource(R.drawable.baseline_visibility_24),
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.8f),
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(12.dp)
                        )
                    }
                }

                Text(
                    text = movie.nameRu ?: movie.nameEn ?: movie.nameOriginal ?: "Без названия",
                    maxLines = 2,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 4.dp, end = 4.dp, top = 4.dp),
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = movie.genres.firstOrNull()?.genre ?: "Без жанра",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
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