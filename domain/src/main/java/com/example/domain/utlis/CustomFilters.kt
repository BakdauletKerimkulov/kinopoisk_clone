package com.example.domain.utlis

data class CustomFilters(
    val genres: Int? = null,
    val countries: Int? = null,
    val order: SortType = SortType.RATING,
    val type: MovieType = MovieType.ALL,
    val ratingFrom: Int = 0,
    val ratingTo: Int = 10,
    val yearFrom: Int = 1000,
    val yearTo: Int = 3000,
    val imdbId: String? = null,
    val keyword: String? = null
)
