package com.example.ui_home.film_page.modules

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.common.MovieCard
import com.example.domain.models.Movie

@Composable
fun MovieListModule(
    headText: String,
    movieList: List<Movie>,
    modifier: Modifier = Modifier,
    showTextButton: Boolean = true,
    onMovieClick: (Int) -> Unit,
    onSimilarClick: () -> Unit
) {
    val itemModifier = Modifier
        .width(150.dp)
        .height(280.dp)

    Column {
        Row(
            modifier = modifier.padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = headText, fontSize = 24.sp, fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.weight(1f))

            if (showTextButton && movieList.size > 20) {
                TextButton(onClick = onSimilarClick) {
                    Text("Все >")
                }
            }
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(movieList.size) { index ->
                val movie = movieList[index]
                MovieCard(
                    movie = movie,
                    onMovieClick = onMovieClick,
                    modifier = itemModifier
                )
            }
        }
    }
}