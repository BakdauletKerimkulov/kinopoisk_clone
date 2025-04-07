package com.example.domain.utlis

data class CustomFilters(
    val genres: Int?,
    val countries: Int?,
    val order: OrderFilterType,
    val type: MovieType,
    val ratingFrom: Double,
    val ratingTo: Double,
    val yearFrom: Int,
    val yearTo: Int,
    val imdbId: String?,
    val keyword: String?
)
