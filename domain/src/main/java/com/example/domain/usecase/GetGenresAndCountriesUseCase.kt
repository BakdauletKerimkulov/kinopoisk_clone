package com.example.domain.usecase

import com.example.domain.models.GenresAndCountries
import com.example.domain.repository.MoviesRepository
import javax.inject.Inject

class GetGenresAndCountriesUseCase @Inject constructor(
    private val repository: MoviesRepository
) {
    suspend operator fun invoke(): GenresAndCountries {
        return repository.getFilters()
    }
}