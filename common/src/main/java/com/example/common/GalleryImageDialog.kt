package com.example.common

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.domain.models.Image

@Composable
fun ImageGalleryDialog(
    images: List<Image>,
    startIndex: Int = 0,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            SwipeableZoomableGallery(
                imageUrls = images.map { it.imageUrl },
                startIndex = startIndex,
                modifier = Modifier.fillMaxSize()
            )

            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
fun SwipeableZoomableGallery(
    imageUrls: List<String>,
    modifier: Modifier = Modifier,
    startIndex: Int
) {
    val pagerState = rememberPagerState(initialPage = startIndex, pageCount = { imageUrls.size })
    var isZoomed by remember { mutableStateOf(false) }

    HorizontalPager(
        state = pagerState,
        modifier = modifier,
        userScrollEnabled = !isZoomed
    ) { page ->
        ZoomableImageWithPan(
            imageUrl = imageUrls[page],
            modifier = Modifier.fillMaxSize(),
            onZoomChanged = { zoomed -> isZoomed = zoomed }
        )
    }
}

@Composable
fun ZoomableImageWithPan(
    imageUrl: String,
    modifier: Modifier = Modifier,
    minScale: Float = 1f,
    maxScale: Float = 4f,
    onZoomChanged: (Boolean) -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    val transformableState = rememberTransformableState { zoomChange, panChange, _ ->
        scale = (scale * zoomChange).coerceIn(minScale, maxScale)
        onZoomChanged(scale > 1f)

        // Обновляем offset только если изображение увеличено
        if (scale > 1f) {
            offset += panChange
        }
    }

    val animatedScale by animateFloatAsState(scale, label = "zoom_anim")

    Box(
        modifier = modifier
            .background(Color.Black.copy(alpha = 0.8f))
            .pointerInput(Unit) {
                detectTapGestures(
                    onDoubleTap = {
                        if (scale > minScale) {
                            scale = minScale
                            offset = Offset.Zero
                            onZoomChanged(false)
                        } else {
                            scale = 3f
                            onZoomChanged(true)
                        }
                    }
                )
            }
            .graphicsLayer(
                scaleX = animatedScale,
                scaleY = animatedScale,
                translationX = offset.x,
                translationY = offset.y,
                transformOrigin = TransformOrigin.Center
            )
            .transformable(
                enabled = scale > 1f,
                state = transformableState
            )
    ) {
        GlideImageWithPreview(
            imageLink = imageUrl,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )
    }
}