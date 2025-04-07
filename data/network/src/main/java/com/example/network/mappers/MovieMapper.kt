package com.example.network.mappers

import com.example.domain.models.Movie
import com.example.network.models.MovieDto

fun MovieDto.toMovie(): Movie {
    return Movie(
        kinopoiskId = kinopoiskId,
        imdbId = imdbId,
        nameRu = nameRu,
        nameEn = nameEn,
        nameOriginal = nameOriginal,
        countries = countries.map { it.toCountry() },
        genres = genres.map { it.toGenre() },
        ratingKinopoisk = ratingKinopoisk,
        ratingImdb = ratingImdb,
        year = year,
        type = type,
        posterUrl = posterUrl,
        posterUrlPreview = posterUrlPreview
    )
}