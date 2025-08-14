package com.example.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PersonDto(
    val personId: Int,
    val webUrl: String?,
    val nameRu: String?,
    val nameEn: String?,
    val sex: String?,
    val posterUrl: String,
    val growth: Int?,
    val birthday: String?,
    val death: String?,
    val age: Int?,
    val birthplace: String?,
    val deathplace: String?,
    val hasAwards: Int?,
    val profession: String?,
    val facts: List<String>,
    val spouces: List<SpouceDto> = emptyList(),
    val films: List<FilmDto>,
)

@JsonClass(generateAdapter = true)
data class SpouceDto(
    val personId: Int,
    val name: String?,
    val divorced: Boolean,
    val divorcedReason: String?,
    val sex: String,
    val children: Int,
    val webUrl: String,
    val relation: String
)

@JsonClass(generateAdapter = true)
data class FilmDto(
    val filmId: Int,
    val nameRu: String?,
    val nameEn: String?,
    val rating: String?,
    val general: Boolean,
    val description: String?,
    val professionKey: String,
)
