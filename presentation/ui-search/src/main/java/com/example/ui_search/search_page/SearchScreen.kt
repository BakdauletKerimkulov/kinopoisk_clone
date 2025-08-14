package com.example.ui_search.search_page

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.common.R
import com.example.ui_search.utils.CustomTextField
import com.example.ui_search.utils.MovieLazyColumn

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    searchViewModel: SearchViewModel = hiltViewModel(),
    onFilterClick: () -> Unit = {},
    onMovieClick: (Int) -> Unit = {}
) {
    val movies = searchViewModel.movies.collectAsLazyPagingItems()
    val textState = searchViewModel.text

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.search_screen_background),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.Center)
                .size(300.dp)
                .alpha(0.5f)
        )

        Column(
            modifier = modifier
                .fillMaxSize()
                .systemBarsPadding()
                .statusBarsPadding()
        ) {
            CustomTextField(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                value = textState,
                onValueChange = { newText ->
                    searchViewModel.onTextChange(newText)
                },
                placeholder = "Фильмы, актеры, режиссеры",
                onFilterClick = onFilterClick
            )

            MovieLazyColumn(
                movies = movies,
                onMovieClick = onMovieClick,
                textState = textState,
                horizontal = true
            )
        }
    }
}