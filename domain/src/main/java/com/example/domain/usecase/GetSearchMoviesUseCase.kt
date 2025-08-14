package com.example.domain.usecase

import com.example.domain.repository.SearchRepository
import javax.inject.Inject

class GetSearchMoviesUseCase @Inject constructor(
    private val repository: SearchRepository
) {
    operator fun invoke(keyword: String, page: Int) = repository.getMoviesByKeyword(keyword, page)
}