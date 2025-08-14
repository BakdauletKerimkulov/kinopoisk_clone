package com.example.ui_home.season_page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.ui_home.film_page.MovieDetailsViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.common.BackButton
import com.example.domain.models.Episode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeasonScreen(
    modifier: Modifier = Modifier,
    viewModel: MovieDetailsViewModel,
    onBackClick: () -> Unit
) {
    val seasonCount by viewModel.seasonCount.collectAsState(initial = 0)
    val selectedSeason by viewModel.selectedSeason.collectAsState()
    val episodes by viewModel.filteredSeasonFlow.collectAsState(emptyList())

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "Сезоны и серии") },
                navigationIcon = { BackButton(onBackClick = onBackClick) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding)
        ) {
            Row(
                modifier = Modifier.padding(start = 32.dp, bottom = 16.dp)
            ) {
                Text(
                    "Сезон",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )

                SeasonChangeChip(
                    seasonCount = seasonCount,
                    selectedSeason = selectedSeason,
                    onClick = { viewModel.setSeason(it) }
                )
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 32.dp)
            ) {
                items(episodes) { episode ->
                    EpisodeItem(episode = episode)
                }

                item {
                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}

@Composable
fun EpisodeItem(
    modifier: Modifier = Modifier,
    episode: Episode
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = "${episode.episodeNumber} серия. ${episode.nameRu ?: episode.nameEn ?: ""}",
            fontWeight = FontWeight.Medium, fontSize = 18.sp
        )
        Text(
            text = episode.releaseDate ?: "",
            fontSize = 12.sp,
            color = Color.Gray.copy(alpha = 0.8f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EpisodeItemPreview() {
    val episode = Episode(
        seasonNumber = 1,
        episodeNumber = 1,
        nameRu = "Название серии",
        nameEn = "Episode Name",
        synopsis = "Описание серии",
        releaseDate = "2023-01-01"
    )

    EpisodeItem(episode = episode)
}

@Composable
fun SeasonChangeChip(
    modifier: Modifier = Modifier,
    seasonCount: Int,
    selectedSeason: Int,
    onClick: (Int) -> Unit
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(start = 16.dp, end = 32.dp)
    ) {
        items(seasonCount) { index ->
            val seasonNumber = index + 1
            FilterChip(
                selected = selectedSeason == seasonNumber,
                onClick = { onClick(seasonNumber) },
                label = { Text(text = seasonNumber.toString()) },
                shape = RoundedCornerShape(16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SeasonChangeChipPreview() {
    Row(
        modifier = Modifier.padding(start = 32.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            "Сезон",
            textAlign = TextAlign.Center,
            modifier = Modifier.align(Alignment.CenterVertically)
        )

        SeasonChangeChip(
            modifier = Modifier.align(Alignment.CenterVertically),
            seasonCount = 3,
            selectedSeason = 2,
            onClick = {}
        )
    }
}