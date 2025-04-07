package com.example.domain.usecase

import com.example.domain.repository.MovieDetailsRepository
import javax.inject.Inject

class GetSimilarsUseCase @Inject constructor(
    private val repository: MovieDetailsRepository
) {
    suspend operator fun invoke(id: Int) = repository.getSimilarMovies(id)
}