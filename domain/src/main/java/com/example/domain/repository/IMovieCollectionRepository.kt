package com.example.domain.repository

import androidx.paging.PagingData
import com.example.domain.models.Movie
import com.example.domain.models.UserCollection
import kotlinx.coroutines.flow.Flow

interface IMovieCollectionRepository {
    fun getAllCollections() : Flow<List<UserCollection>>

    suspend fun addCollection(collectionName: String)

    suspend fun removeCollection(collectionId: Int)

    suspend fun addMovieToCollection(movieId: Int, collectionId: Int)

    suspend fun removeMovieFromCollection(movieId: Int, collectionId: Int)

    suspend fun renameCollection(collectionId: Int, newName: String)

    suspend fun insertMovie(movie: Movie)

    suspend fun removeMovie(movieId: Int)

    suspend fun isMovieExists(movieId: Int) : Boolean

    suspend fun getCollectionByName(collectionName: String) : Int?

    fun getMoviesFromCollectionPaging(collectionId: Int) : Flow<PagingData<Movie>>

    suspend fun isInCollectionByCollectionName(movieId: Int, collectionName: String) : Flow<Boolean>

    fun isMovieInCollection(collectionId: Int, movieId: Int) : Flow<Boolean>

    suspend fun deleteAllMoviesInCollection(collectionId: Int)
}