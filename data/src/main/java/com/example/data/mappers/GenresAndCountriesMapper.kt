package com.example.data.mappers

import com.example.domain.models.GenresAndCountries
import com.example.network.models.FiltersResponseDto

fun FiltersResponseDto.toFilters(): GenresAndCountries {
    return GenresAndCountries(
        genres = this.genres.map { it.toGenre() },
        countries = this.countries.map { it.toCountry() }
    )
}