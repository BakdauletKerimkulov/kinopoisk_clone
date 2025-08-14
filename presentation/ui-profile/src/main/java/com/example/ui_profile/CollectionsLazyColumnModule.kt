package com.example.ui_profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.common.CollectionNameChangeDialog
import com.example.common.R
import com.example.domain.models.UserCollection

@Composable
fun CollectionsLazyColumnModule(
    modifier: Modifier = Modifier,
    gridHeight: Dp,
    movieCollections: List<UserCollection>,
    onDeleteCollection: (Int) -> Unit,
    onCollectionClick: (String, Int) -> Unit,
    onClick: (Int) -> Unit
) {
    val isDarkMode = isSystemInDarkTheme()
    var isDialogOpen by remember { mutableStateOf(false) }
    var collectionId by remember { mutableIntStateOf(0) }
    var text by remember { mutableStateOf("") }

    if (isDialogOpen) {
        CollectionNameChangeDialog(
            headText = "Измените название",
            prefilledText = text,
            onDismiss = { isDialogOpen = false },
            onConfirm = { newCollectionName -> onCollectionClick(newCollectionName, collectionId) }
        )
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        userScrollEnabled = false,
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(gridHeight)
    ) {
        items(movieCollections) { collection ->
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .border(
                        width = 1.5.dp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .background(Color.Transparent)
                    .clickable(
                        onClick = { onClick(collection.id) } ),
                contentAlignment = Alignment.Center
            ) {
                if (!collection.isDefault) {
                    IconButton(
                        onClick = { onDeleteCollection(collection.id) },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = null
                        )
                    }
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        painter = when (collection.collectionName) {
                            "Любимые" -> {
                                if (isDarkMode) painterResource(R.drawable.baseline_favorite_24)
                                else painterResource(R.drawable.baseline_favorite_border_24)
                            }

                            "Хочу посмотреть" -> {
                                if (isDarkMode) painterResource(R.drawable.baseline_bookmark_24)
                                else painterResource(R.drawable.baseline_bookmark_border_24)
                            }

                            else -> painterResource(R.drawable.person_24px)
                        },
                        contentDescription = null,
                        modifier = Modifier.size(36.dp),
                        tint = when (collection.collectionName) {
                            "Любимые" -> if (isDarkMode) Color.Red.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurface
                            "Хочу посмотреть" -> if (isDarkMode) Color.Yellow.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurface
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )

                    Text(collection.collectionName)

                    Box(
                        modifier = Modifier
                            .background(
                                MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(vertical = 4.dp, horizontal = 16.dp)
                    ) {
                        Text(
                            collection.movieCount.toString(),
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }
    }
}