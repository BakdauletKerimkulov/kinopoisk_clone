package com.example.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey
    val kinopoiskId : Int,
    @ColumnInfo(name = "imdb_id")
    val imdbId: String?,
    @ColumnInfo(name = "name_ru")
    val nameRu: String?,
    @ColumnInfo(name = "name_en")
    val nameEn: String?,
    @ColumnInfo(name = "name_original")
    val nameOriginal: String?,
    @ColumnInfo(name = "countries")
    val countries: List<CountryEntity>,
    @ColumnInfo(name = "genres")
    val genres: List<GenreEntity>,
    @ColumnInfo(name = "rating_kp")
    val ratingKinopoisk: Double?,
    @ColumnInfo(name = "rating_imdb")
    val ratingImdb: Double?,
    val year: Int?,
    val type: String?,
    @ColumnInfo(name = "poster_url")
    val posterUrl: String,
    @ColumnInfo(name = "poster_url_preview")
    val posterUrlPreview: String,
    val description: String? = null,
    @ColumnInfo(name = "film_length")
    val filmLength: String? = null
)

@Entity
data class GenreEntity(
    val id: Int?,
    @PrimaryKey
    val genre: String
)

@Entity
data class CountryEntity(
    val id: Int?,
    @PrimaryKey
    val country: String
)