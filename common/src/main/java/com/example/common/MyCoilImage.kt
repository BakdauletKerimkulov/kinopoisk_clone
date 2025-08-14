package com.example.common

import android.graphics.drawable.BitmapDrawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.palette.graphics.Palette
import coil.request.ImageRequest
import coil.transform.Transformation
import coil3.compose.AsyncImage
import com.skydoves.landscapist.coil.CoilImage
import com.skydoves.landscapist.palette.BitmapPalette

@Composable
fun MyCoilImage(
    imageLink: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
    transformations: List<Transformation> = emptyList(),
    onLoading: () -> Unit = {},
    bitPalette: (Palette) -> Unit = {}
) {
    CoilImage(
        imageRequest = ImageRequest
            .Builder(LocalContext.current)
            .data(imageLink)
            .error(R.drawable.placeholder)
            .crossfade(true)
            .transformations(transformations)
            .build(),
        alignment = Alignment.Center,
        modifier = modifier,
        loading = {
            Image(
                painter = painterResource(id = R.drawable.placeholder),
                contentDescription = null,
                modifier = modifier.fillMaxSize()
            )
            onLoading()
        },
        failure = { onLoading() },
        bitmapPalette = BitmapPalette { palette ->
            bitPalette(palette)
        },
        contentScale = contentScale
    )
}

@Composable
fun MyCoilImage1(
    imageLink: String,
    description: String,
    modifier: Modifier = Modifier,
    transformations: List<Transformation> = emptyList(),
    bitPalette: (Palette?) -> Unit = {}
) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(imageLink)
            .error(R.drawable.placeholder)
            .crossfade(true)
            .transformations(transformations)
            .allowHardware(false) //Для palette
            .build(),
        contentDescription = description,
        modifier = modifier,
        contentScale = ContentScale.Fit,
        onSuccess = { success ->
            val drawable = success.result.image
            if (drawable is BitmapDrawable) {
                val bitmap = drawable.bitmap
                Palette.from(bitmap).generate { palette ->
                    bitPalette(palette)
                }
            } else {
                bitPalette(null)
            }
        },
        placeholder = painterResource(R.drawable.placeholder)
    )
}