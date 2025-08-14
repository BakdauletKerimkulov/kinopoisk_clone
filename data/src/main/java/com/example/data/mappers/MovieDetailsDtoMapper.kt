package com.example.data.mappers

import com.example.domain.models.Country
import com.example.domain.models.Genre
import com.example.domain.models.MovieDetails
import com.example.network.models.CountryDto
import com.example.network.models.GenreDto
import com.example.network.models.MovieDetailsDto

fun MovieDetailsDto.toMovieDetails() : MovieDetails {
    return MovieDetails(
        kinopoiskId,
        kinopoiskHDId,
        imdbId,
        nameRu,
        nameEn,
        nameOriginal,
        posterUrl,
        posterUrlPreview,
        coverUrl,
        logoUrl,
        reviewsCount,
        ratingGoodReview,
        ratingGoodReviewVoteCount,
        ratingKinopoisk,
        ratingKinopoiskVoteCount,
        ratingImdb,
        ratingImdbVoteCount,
        ratingFilmCritics,
        ratingFilmCriticsVoteCount,
        ratingAwait,
        ratingAwaitCount,
        ratingRfCritics,
        ratingRfCriticsVoteCount,
        webUrl,
        year,
        filmLength,
        slogan,
        description,
        shortDescription,
        editorAnnotation,
        isTicketsAvailable,
        productionStatus,
        type,
        ratingMpaa,
        ratingAgeLimits,
        hasImax,
        has3D,
        lastSync,
        countries.map { it.toCountry() },
        genres.map { it.toGenre() },
        startYear,
        endYear,
        serial,
        shortFilm,
        completed
    )
}

fun CountryDto.toCountry() : Country {
    return Country(
        id = id,
        country = country
    )
}

fun GenreDto.toGenre() : Genre {
    return Genre(
        id = id,
        genre = genre
    )
}