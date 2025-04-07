package com.example.ui_home.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
    onMovieClick: (Int) -> Unit,
    onCollectionClick: (String) -> Unit
) {
    val collectionMap by viewModel.collection.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SkillCinema") }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier.padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            collectionMap.forEach { (name, dataFlow) ->
                item(key = name) {
                    MovieSection(name = name, data = dataFlow, onCollectionClick = { onCollectionClick(name) }, onMovieClick = onMovieClick)
                }
            }
        }
    }
}