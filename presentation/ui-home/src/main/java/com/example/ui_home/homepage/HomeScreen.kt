package com.example.ui_home.homepage

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.common.R
import com.example.ui_home.utils.MovieError.NetworkError
import com.example.ui_home.utils.MovieError.ServerError
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
    onMovieClick: (Int) -> Unit,
    onCollectionClick: (String) -> Unit
) {
    val state by viewModel.state.collectAsState()
    val scope = rememberCoroutineScope()
    val pullToRefreshState = rememberPullToRefreshState()

    val sectionsItems = state.collections.mapValues { (_, flow) ->
        flow.collectAsLazyPagingItems()
    }

    val allFailed = sectionsItems.values.all { it.loadState.refresh is LoadState.Error }
    val allLoading = sectionsItems.values.all { it.loadState.refresh is LoadState.Loading }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.app_name)) })
        }
    ) { innerPadding ->

        AnimatedVisibility(
            visible = allLoading || allFailed || sectionsItems.isNotEmpty(),
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            when {
                allFailed -> {
                    val error = sectionsItems.values.firstNotNullOfOrNull {
                        it.loadState.refresh as? LoadState.Error
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = when (error?.error) {
                                is NetworkError -> stringResource(R.string.error_network)
                                is ServerError -> stringResource(R.string.error_server)
                                else -> stringResource(R.string.error_generic)
                            },
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = {
                            scope.launch {
                                viewModel.dispatch(HomeAction.Retry)
                                sectionsItems.values.forEach { it.retry() }
                            }
                        }) {
                            Text(stringResource(R.string.retry_button))
                        }
                    }
                }

                allLoading -> {
                    Box(modifier = Modifier.fillMaxSize()) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                }

                else -> {
                    PullToRefreshBox(
                        isRefreshing = state.isRefreshing,
                        onRefresh = {
                            scope.launch {
                                viewModel.dispatch(HomeAction.Refresh)
                                sectionsItems.values.forEach { it.refresh() }
                            }
                        },
                        state = pullToRefreshState,
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopCenter,
                        indicator = {
                            PullToRefreshIndicator(
                                state = pullToRefreshState,
                                isRefreshing = state.isRefreshing
                            )
                        }
                    ) {
                        LazyColumn(
                            modifier = modifier
                                .padding(innerPadding)
                                .fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            sectionsItems.forEach { (name, lazyItems) ->
                                item(key = name) {
                                    MovieSection(
                                        name = name,
                                        movies = lazyItems,
                                        onCollectionClick = { onCollectionClick(name) },
                                        onMovieClick = onMovieClick,
                                        viewModel = viewModel
                                    )
                                }
                            }
                            item {
                                Spacer(modifier = Modifier.height(150.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PullToRefreshIndicator(
    state: PullToRefreshState,
    isRefreshing: Boolean,
    modifier: Modifier = Modifier,
    contentColor: Color = MaterialTheme.colorScheme.primary,
    scale: Boolean = true
) {
    val distanceFraction = state.distanceFraction.coerceIn(0f, 1.5f) // безопасно

    Box(
        modifier = modifier
            .zIndex(1f)
            .fillMaxWidth()
            .padding(top = 8.dp), // отступ сверху
        contentAlignment = Alignment.TopCenter
    ) {
        val transition = updateTransition(targetState = isRefreshing, label = "refreshTransition")
        val size by transition.animateDp(
            transitionSpec = { tween(300, easing = FastOutSlowInEasing) },
            label = "size"
        ) { refreshing ->
            if (refreshing) 36.dp else 24.dp
        }

        CircularProgressIndicator(
            modifier = Modifier
                .size(size)
                .graphicsLayer {
                    if (scale) {
                        scaleX = distanceFraction
                        scaleY = distanceFraction
                    }
                },
            color = contentColor,
            strokeWidth = 3.dp
        )
    }
}