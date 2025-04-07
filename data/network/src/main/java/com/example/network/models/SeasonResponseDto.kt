package com.example.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SeasonResponseDto(
    val total: Int,
    val items: List<SeasonDto>
)