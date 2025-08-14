package com.example.ui_home.film_page.modules

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun SeasonModule(
    modifier: Modifier = Modifier,
    seasonCount: Int,
    episodesCount: Int,
    onSeasonClick: () -> Unit
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = "Сезоны и серии", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(text = stringFormat(seasonCount, episodesCount))
        }

        Spacer(modifier = Modifier.weight(1f))

        TextButton(onClick = onSeasonClick) {
            Text(text = "Все")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SeasonModulePreview() {
    SeasonModule(seasonCount = 1, episodesCount = 5, onSeasonClick = {})
}

private fun stringFormat(season: Int, episodes: Int): String {
    return if (season < 1) {
        "$episodes серии"
    } else if (season == 1) {
        "$season сезон, $episodes серии"
    } else if (season == 2 || season == 3 || season == 4) {
        "$season сезона, $episodes серии"
    } else {
        "$season сезонов, $episodes серий"
    }
}