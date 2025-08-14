package com.example.domain.models

data class Person(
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
    val spouces: List<Spouce>,
    val films: List<Film>
)

data class Spouce(
    val personId: Int,
    val name: String?,
    val divorced: Boolean,
    val divorcedReason: String?,
    val sex: String,
    val children: Int,
    val webUrl: String,
    val relation: String
)

data class Film(
    val filmId: Int,
    val nameRu: String?,
    val nameEn: String?,
    val rating: String?,
    val general: Boolean,
    val description: String?,
    val professionKey: String,
)