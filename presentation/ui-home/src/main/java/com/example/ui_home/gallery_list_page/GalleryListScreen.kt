package com.example.ui_home.gallery_list_page

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.common.BackButton
import com.example.common.GlideImageWithPreview
import com.example.common.ImageGalleryDialog
import com.example.domain.utlis.ImagesType
import kotlin.enums.EnumEntries

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryListScreen(
    viewModel: GalleryListViewModel = hiltViewModel(),
    onBackClick: () -> Unit
) {
    val selectedFilter = viewModel.selectedFilterImages.collectAsState().value
    val images = viewModel.images.collectAsLazyPagingItems()

    var showImage by remember { mutableStateOf(false) }
    var selectedIndex by remember { mutableIntStateOf(0) }
    val currentImages = remember(images.itemSnapshotList.items) { images.itemSnapshotList.items }

    if (showImage) {
        ImageGalleryDialog(
            images = currentImages,
            startIndex = selectedIndex,
            onDismiss = { showImage = false }
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Галерея") },
                navigationIcon = {
                    BackButton { onBackClick() }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            GalleryFilterChip(
                filterItems = ImagesType.entries,
                selected = selectedFilter,
                onClick = { viewModel.setFilterImages(it) }
            )

            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                verticalItemSpacing = 4.dp,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp)
            ) {
                items(images.itemCount) { index ->
                    val image = images[index]
                    image?.let {
                        GlideImageWithPreview(
                            modifier = Modifier
                                .fillMaxWidth()
                                .wrapContentHeight()
                                .clip(shape = RoundedCornerShape(8.dp))
                                .clickable(onClick = { showImage = true; selectedIndex = index }),
                            imageLink = image.previewUrl,
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GalleryFilterChip(
    filterItems: EnumEntries<ImagesType>,
    selected: ImagesType,
    onClick: (ImagesType) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.padding(bottom = 8.dp, start = 16.dp, end = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(filterItems.toList(), key = { index, item -> item.ordinal }) { _, item ->
            FilterChip(
                selected = selected == item,
                onClick = { onClick(item) },
                label = { Text(text = item.type) },
                shape = RoundedCornerShape(16.dp)
            )
        }
    }
}