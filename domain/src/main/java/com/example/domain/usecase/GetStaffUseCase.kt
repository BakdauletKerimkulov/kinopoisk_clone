package com.example.domain.usecase

import com.example.domain.mappers.toMovie
import com.example.domain.models.Movie
import com.example.domain.repository.MovieDetailsRepository
import com.example.domain.repository.StaffRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetStaffUseCase @Inject constructor(
    private val repository: StaffRepository,
    private val movieRepository: MovieDetailsRepository
) {
    suspend operator fun invoke(id: Int) = repository.getStaffById(id)

    suspend fun getPersonById(id: Int) = repository.getPersonById(id)

    fun getFilmsOfActor(
        listId: List<Int>, maxConcurrent: Int = 10
    ): Flow<List<Movie>> = flow {
        if (listId.isEmpty()) {
            emit(emptyList()) //Эмитим пустой список
            return@flow
        }

        //Делим список ID на чанки по maxConcurrent элементов
        listId.chunked(maxConcurrent).forEach { chunk ->
            // Запускаем параллельно запросы по каждому ID в чанке
            val result = coroutineScope {
                val deferred = chunk.map { movieId ->
                    async(Dispatchers.IO) {
                        try {
                            movieRepository.getMovieById(movieId).getOrNull()
                        } catch (_: Exception) {
                            null
                        }
                    }
                }
                deferred.awaitAll().filterNotNull().map { it.toMovie() }
            }
            //Флоу эмитит данные по чанкам
            emit(result)
        }
    }.flowOn(Dispatchers.IO)
}