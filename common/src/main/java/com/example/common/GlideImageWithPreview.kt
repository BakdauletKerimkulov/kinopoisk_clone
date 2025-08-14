package com.example.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.bumptech.glide.integration.compose.placeholder

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun GlideImageWithPreview(
    modifier: Modifier = Modifier,
    imageLink: String,
    contentDescription: String? = null,
    contentScale: ContentScale = ContentScale.Fit
) {
    GlideImage(
        model = imageLink,
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = contentScale,
        loading = placeholder(R.drawable.placeholder),
        failure = placeholder(R.drawable.placeholder)
    )
}