package com.example.ui_profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.common.CollectionNameChangeDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
    onMovieClick: (Int) -> Unit,
    onCollectionClick: () -> Unit
) {
    val movies = viewModel.viewedMoviesFlow.collectAsLazyPagingItems()

    val uiState by viewModel.uiState.collectAsState()

    val movieCollections = uiState.movieCollections

    val rows = (movieCollections.size + 1) / 2
    val gridHeight = remember(movieCollections) {
        (200.dp * rows) + (16.dp * (rows - 1).coerceAtLeast(0))
    }

    var isDialogOpen by remember { mutableStateOf(false) }

    CollectionDialog(
        isOpen = isDialogOpen,
        onDismiss = { isDialogOpen = false },
        onConfirm = { viewModel.onAddCollection(it) }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SkillCinema") },
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier.padding(innerPadding),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                ViewedModule(
                    text = "Просмотрено",
                    movies = movies,
                    onMovieClick = onMovieClick,
                    onCollectionClick = onCollectionClick,
                    onDeleteViewedCollection = { viewModel.onDeleteViewedCollection() }
                )
            }

            item {
                CollectionsModule(
                    headerText = "Коллекции",
                    showCollection = { isDialogOpen = it }
                )
            }

            item {
                CollectionsLazyColumnModule(
                    gridHeight = gridHeight,
                    movieCollections = movieCollections,
                    onDeleteCollection = { viewModel.onDeleteCollection(it) },
                    onCollectionClick = { newCollectionName, collectionId ->
                        viewModel.onChangeCollectionName(newCollectionName = newCollectionName, collectionId = collectionId)
                    },
                    onClick = { collectionId -> viewModel.onCollectionClick(collectionId); onCollectionClick() }
                )
            }

            item {
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}

@Composable
fun CollectionDialog(
    isOpen: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    if (isOpen) {
        CollectionNameChangeDialog(
            onDismiss = onDismiss,
            onConfirm = onConfirm
        )
    }
}