package com.example.data.mappers

import com.example.domain.models.Country
import com.example.domain.models.Genre
import com.example.domain.models.Movie
import com.example.local.entity.CountryEntity
import com.example.local.entity.GenreEntity
import com.example.local.entity.MovieEntity

fun MovieEntity.toMovie(): Movie {
    return Movie(
        kinopoiskId = kinopoiskId,
        imdbId = imdbId,
        nameRu = nameRu,
        nameEn = nameEn,
        nameOriginal = nameOriginal,
        posterUrl = posterUrl,
        posterUrlPreview = posterUrlPreview,
        year = year,
        filmLength = filmLength,
        countries = countries.map { it.toCountry() },
        genres = genres.map { it.toGenre() },
        ratingKinopoisk = ratingKinopoisk,
        ratingImdb = ratingImdb,
        type = type,
        description = description,
    )
}

fun CountryEntity.toCountry(): Country {
    return Country(
        id = id,
        country = country
    )
}

fun GenreEntity.toGenre(): Genre {
    return Genre(
        id = id,
        genre = genre
    )
}

fun Movie.toMovieEntity() : MovieEntity {
    return MovieEntity(
        kinopoiskId = kinopoiskId,
        imdbId = imdbId,
        nameRu = nameRu,
        nameEn = nameEn,
        nameOriginal = nameOriginal,
        posterUrl = posterUrl,
        posterUrlPreview = posterUrlPreview,
        year = year,
        filmLength = filmLength,
        countries = countries.map { it.toCountryEntity() },
        genres = genres.map { it.toGenreEntity() },
        ratingKinopoisk = ratingKinopoisk,
        ratingImdb = ratingImdb,
        type = type,
        description = description,
    )
}

fun Genre.toGenreEntity() : GenreEntity {
    return GenreEntity(
        id = id,
        genre = genre
    )
}

fun Country.toCountryEntity() : CountryEntity {
    return CountryEntity(
        id = id,
        country = country
    )
}