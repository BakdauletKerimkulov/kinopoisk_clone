package com.example.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SimilarResponseDto(
    val total: Int,
    val items: List<SimilarDto>
)