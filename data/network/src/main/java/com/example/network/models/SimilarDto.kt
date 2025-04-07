package com.example.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SimilarDto(
    val filmId: Int,
    val nameRu: String?,
    val nameEn: String?,
    val nameOriginal: String?,
    val posterUrl: String,
    val posterUrlPreview: String,
    val relationType: String = "SIMILAR"
)