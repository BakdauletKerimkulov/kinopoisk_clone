package com.example.network.models

data class FiltersResponseDto(
    val genres: List<GenreDto>,
    val countries: List<CountryDto>
)
