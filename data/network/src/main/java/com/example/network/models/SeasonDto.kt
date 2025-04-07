package com.example.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SeasonDto(
    val number: Int,
    val episodes: List<EpisodeDto>
)