package com.example.ui_home.staff_list_screen

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.common.BackButton
import com.example.ui_home.film_page.MovieDetailsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaffListScreen(
    modifier: Modifier = Modifier,
    viewModel: MovieDetailsViewModel,
    titleText: String,
    onBackClick: () -> Unit,
    onStaffClick: (Int) -> Unit
) {
    val actors by viewModel.actors.collectAsState()
    val staff by viewModel.staff.collectAsState()

    val staffList = when (titleText) {
        "В фильме снимались" -> actors
        "Над фильмом работали" -> staff
        else -> actors
    }

    Log.d("StaffListScreen", "titleText: $titleText, staffList size: ${staffList.size}")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(titleText) },
                navigationIcon = { BackButton(onBackClick = onBackClick) }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier.padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(staffList) { person ->
                StaffListItem(
                    person = person,
                    onStaffClick = onStaffClick
                )
            }

            item {
                Spacer(modifier = Modifier.height(50.dp))
            }
        }
    }
}