package com.example.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.domain.models.Movie
import com.example.domain.models.UserCollection
import com.example.domain.repository.IMovieCollectionRepository
import com.example.data.mappers.toMovie
import com.example.data.mappers.toMovieEntity
import com.example.data.mappers.toUserCollection
import com.example.local.local_data_source.ILocalMovieDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MovieCollectionRepositoryImpl @Inject constructor(
    private val localRepository: ILocalMovieDataSource
) : IMovieCollectionRepository {
    override fun getAllCollections(): Flow<List<UserCollection>> {
        return localRepository.getCollectionsWithMovieCount()
            .map { it.map { collection -> collection.toUserCollection() } }
    }

    override suspend fun addCollection(collectionName: String) {
        localRepository.addCollection(collectionName)
    }

    override suspend fun removeCollection(collectionId: Int) {
        localRepository.removeCollection(collectionId)
    }

    override suspend fun addMovieToCollection(movieId: Int, collectionId: Int) {
        localRepository.addMovieToCollection(movieId = movieId, collectionId = collectionId)
    }

    override suspend fun removeMovieFromCollection(movieId: Int, collectionId: Int) {
        localRepository.removeMovieFromCollection(movieId = movieId, collectionId = collectionId)
    }

    override suspend fun renameCollection(collectionId: Int, newName: String) {
        localRepository.renameCollection(collectionId, newName)
    }

    override suspend fun insertMovie(movie: Movie) {
        localRepository.insertMovie(movie.toMovieEntity())
    }

    override suspend fun removeMovie(movieId: Int) {
        localRepository.deleteMovie(movieId)
    }

    override suspend fun isMovieExists(movieId: Int): Boolean {
        return localRepository.isMovieExists(movieId)
    }

    override suspend fun getCollectionByName(collectionName: String): Int? {
        return localRepository.getCollectionByName(collectionName)
    }

    override fun getMoviesFromCollectionPaging(collectionId: Int): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                localRepository.getMoviesInCollectionPaging(collectionId)
            }
        ).flow
            .map { pagingData ->
                pagingData.map { movieEntity ->
                    movieEntity.toMovie()
                }
            }
    }

    override suspend fun isInCollectionByCollectionName(
        movieId: Int,
        collectionName: String
    ): Flow<Boolean> {
        return localRepository.isInCollectionByCollectionName(movieId, collectionName)
    }

    override fun isMovieInCollection(
        collectionId: Int,
        movieId: Int,
    ): Flow<Boolean> {
        return localRepository.isMovieInCollection(collectionId, movieId)
    }

    override suspend fun deleteAllMoviesInCollection(collectionId: Int) {
        localRepository.deleteAllMoviesInCollection(collectionId)
    }
}