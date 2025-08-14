package com.example.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MovieDto(
    val kinopoiskId: Int,
    val imdbId: String?,
    val nameRu: String?,
    val nameEn: String?,
    val nameOriginal: String?,
    val year: Int?,
    val posterUrl: String,
    val posterUrlPreview: String,
    val countries: List<CountryDto>,
    val genres: List<GenreDto>,
    val duration: Int?, // nullable тип
    val premiereRu: String?,
    val ratingKinopoisk: Double?,
    val ratingImdb: Double?,
    val type: String?
)