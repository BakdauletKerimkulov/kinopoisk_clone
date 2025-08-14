package com.example.domain.models

interface SelectableItem {
    val id : Int?
    val name: String
}

data class GenresAndCountries(
    val genres: List<Genre>,
    val countries: List<Country>
)
