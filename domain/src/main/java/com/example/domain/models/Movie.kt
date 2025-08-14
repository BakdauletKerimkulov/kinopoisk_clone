package com.example.domain.models

data class Movie(
    val kinopoiskId : Int,
    val imdbId: String?,
    val nameRu: String?,
    val nameEn: String?,
    val nameOriginal: String?,
    val countries: List<Country>,
    val genres: List<Genre>,
    val ratingKinopoisk: Double?,
    val ratingImdb: Double?,
    val year: Int?,
    val type: String?,
    val posterUrl: String,
    val posterUrlPreview: String,
    val description: String? = null,
    val filmLength: String? = null,
    val isWatched: Boolean = false //Флаг для отслеживания, был ли фильм уже просмотрен
)