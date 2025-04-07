package com.example.network.mappers

import com.example.domain.models.Image
import com.example.network.models.ImageDto

fun ImageDto.toImage(): Image {
    return Image(imageUrl, previewUrl)
}