package com.example.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MovieResponseDto(
    val total: Int,
    val totalPages: Int?,
    val items: List<MovieDto>
)