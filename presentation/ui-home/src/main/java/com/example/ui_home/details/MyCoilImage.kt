package com.example.ui_home.details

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
import com.example.ui_home.R
import com.skydoves.landscapist.coil.CoilImage
import com.skydoves.landscapist.palette.BitmapPalette

@Composable
fun MyCoilImage(
    imageLink: String,
    modifier: Modifier = Modifier,
    transformations: List<Transformation> = emptyList(),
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
                modifier = Modifier.fillMaxSize()
            )
        },
        bitmapPalette = BitmapPalette { palette ->
            bitPalette(palette)
        },
        contentScale = ContentScale.Fit
    )
}