package com.example.domain.usecase

import androidx.paging.PagingData
import com.example.domain.models.Movie
import com.example.domain.models.UserCollection
import com.example.domain.repository.IMovieCollectionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieCollectionUseCase @Inject constructor(
    private val movieRepository: IMovieCollectionRepository
) {
    suspend fun addMovieToCollection(movieId: Int, collectionId: Int) {
        movieRepository.addMovieToCollection(movieId = movieId, collectionId = collectionId)
    }

    suspend fun removeMovieFromCollection(movieId: Int, collectionId: Int) {
        movieRepository.removeMovieFromCollection(movieId = movieId, collectionId = collectionId)
    }

    fun getAllCollections() : Flow<List<UserCollection>> {
        return movieRepository.getAllCollections()
    }

    suspend fun addCollection(name: String) {
        movieRepository.addCollection(name)
    }

    suspend fun removeCollection(collectionId: Int) {
        movieRepository.removeCollection(collectionId)
    }

    suspend fun updateCollectionName(collectionId: Int, newName: String) {
        movieRepository.renameCollection(collectionId, newName)
    }

    suspend fun addMovie(movie: Movie) {
        movieRepository.insertMovie(movie)
    }

    fun getMoviesFromCollectionPaging(collectionId: Int) : Flow<PagingData<Movie>> {
        return movieRepository.getMoviesFromCollectionPaging(collectionId)
    }

    suspend fun isMovieExists(movieId: Int) : Boolean {
        return movieRepository.isMovieExists(movieId)
    }

    suspend fun getCollectionByName(collectionName: String) : Int? {
        return movieRepository.getCollectionByName(collectionName)
    }

    fun isMovieInCollection(collectionId: Int, movieId: Int) : Flow<Boolean> {
        return movieRepository.isMovieInCollection(collectionId, movieId)
    }

    suspend fun deleteAllMoviesInCollection(collectionId: Int) {
        movieRepository.deleteAllMoviesInCollection(collectionId)
    }
}