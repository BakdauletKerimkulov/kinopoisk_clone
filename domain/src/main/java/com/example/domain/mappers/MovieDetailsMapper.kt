package com.example.domain.mappers

import com.example.domain.models.Movie
import com.example.domain.models.MovieDetails

fun MovieDetails.toMovie(): Movie {
    return Movie(
        kinopoiskId = this.kinopoiskId,
        imdbId = this.imdbId,
        nameRu = this.nameRu,
        nameEn = this.nameEn,
        nameOriginal = this.nameOriginal,
        countries = this.countries,
        genres = this.genres,
        ratingKinopoisk = this.ratingKinopoisk,
        ratingImdb = this.ratingImdb,
        year = this.year ?: 0,
        type = this.type,
        posterUrl = this.posterUrl,
        posterUrlPreview = this.posterUrlPreview
    )
}