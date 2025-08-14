package com.example.data.mappers

import com.example.domain.models.Movie
import com.example.network.models.SearchMovieDto

fun SearchMovieDto.toMovie(): Movie {
    return Movie(
        kinopoiskId = this.filmId,
        nameRu = this.nameRu,
        nameEn = this.nameEn,
        nameOriginal = null,
        imdbId = null,
        ratingImdb = null,
        year = this.year.toIntOrNull() ?: 0,
        countries = this.countries.map { it.toCountry() },
        genres = this.genres.map { it.toGenre() },
        ratingKinopoisk = this.rating?.toDoubleOrNull() ?: 0.0,
        type = this.type,
        filmLength = this.filmLength,
        description = this.description,
        posterUrl = this.posterUrl,
        posterUrlPreview = this.posterUrlPreview
    )
}