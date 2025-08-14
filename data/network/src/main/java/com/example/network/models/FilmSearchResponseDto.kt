package com.example.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class FilmSearchResponseDto(
    val keyword: String,
    val pagesCount: Int,
    val searchFilmsCountResult: Int,
    val films: List<SearchMovieDto>
)

@JsonClass(generateAdapter = true)
data class SearchMovieDto(
    val filmId: Int,
    val nameRu: String?,
    val nameEn: String?,
    val type: String,
    val year: String,
    val description: String?,
    val filmLength: String?,
    val countries: List<CountryDto>,
    val genres: List<GenreDto>,
    val rating: String?,
    val ratingVoteCount: Int?,
    val posterUrl: String,
    val posterUrlPreview: String,
)