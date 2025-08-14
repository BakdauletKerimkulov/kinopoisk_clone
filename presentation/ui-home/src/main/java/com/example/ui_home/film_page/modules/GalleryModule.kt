package com.example.ui_home.film_page.modules

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.example.common.GlideImageWithPreview
import com.example.domain.models.Image

@Composable
fun GalleryModule(
    headText: String,
    images: LazyPagingItems<Image>,
    modifier: Modifier = Modifier,
    onImageClick: (String) -> Unit = {},
    onGalleryClick: () -> Unit = {}
) {
    val itemsCount = minOf(images.itemCount, 20)

    val hasMore = images.loadState.append != LoadState.NotLoading(endOfPaginationReached = true)
    val showMoreButton = images.itemCount > 20 || hasMore

    Column {
        Row(
            modifier = modifier.padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = headText, fontSize = 24.sp, fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.weight(1f))

            if (showMoreButton) {
                TextButton(onClick = onGalleryClick) {
                    Text("Все >")
                }
            }
        }

        if (images.itemCount != 0) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(itemsCount) { index ->
                    val image = images[index]
                    image?.let {
                        GlideImageWithPreview(
                            imageLink = it.previewUrl,
                            modifier = Modifier
                                .height(200.dp)
                                .width(280.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onImageClick(it.imageUrl) },
                            contentDescription = "Image",
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        } else {
            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Нет изображений",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .alpha(0.8f)
                )
            }
        }
    }
}