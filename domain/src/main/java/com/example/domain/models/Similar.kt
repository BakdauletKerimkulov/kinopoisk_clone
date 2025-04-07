package com.example.domain.models

data class Similar(
    val filmId: Int,
    val nameRu: String?,
    val nameEn: String?,
    val nameOriginal: String?,
    val posterUrl: String,
    val posterUrlPreview: String,
    val relationType: String = "SIMILAR"
)
