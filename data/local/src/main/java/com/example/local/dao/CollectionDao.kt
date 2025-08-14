package com.example.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.local.entity.MovieEntity
import com.example.local.entity.UserCollectionEntity
import com.example.local.entity.UserCollectionMoviesEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CollectionDao {
    //Получить все коллекции
    @Query("SELECT * FROM user_collections ORDER BY isDefault DESC, collectionName")
    fun getAllCollections(): Flow<List<UserCollectionEntity>>

    //Проверять, существует ли коллекция с заданным айди
    @Query("SELECT EXISTS(SELECT 1 FROM user_collections WHERE collectionId = :collectionId)")
    suspend fun collectionExists(collectionId: Int): Boolean

    //Получить фильмы в коллекции
    @Query("SELECT m.* FROM movies m INNER JOIN user_collection_movies ucm ON m.kinopoiskId = ucm.movieId WHERE ucm.collectionId = :collectionId")
    fun getMoviesFromCollection(collectionId: Int): Flow<List<MovieEntity>>

    //Получить коллекцию по имени
    @Query("SELECT * FROM user_collections WHERE collectionName = :collectionName")
    suspend fun getCollectionByName(collectionName: String): UserCollectionEntity?

    //Проверить, есть ли фильм в коллекции
    @Query("SELECT EXISTS(SELECT 1 FROM user_collection_movies WHERE collectionId = :collectionId AND movieId = :movieId)")
    fun isMovieInCollection(collectionId: Int, movieId: Int): Flow<Boolean>

    //Добавить айди фильма в коллекцию
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addMovieToCollection(movie: UserCollectionMoviesEntity)

    //Удалить айди фильма из коллекции
    @Delete
    suspend fun deleteMovieFromCollection(movie: UserCollectionMoviesEntity)

    //Получить пагинированный список фильмов в коллекции
    @Query("SELECT m.* FROM movies m INNER JOIN user_collection_movies ucm ON m.kinopoiskId = ucm.movieId WHERE ucm.collectionId = :collectionId")
    fun getMoviesInCollectionPaging(collectionId: Int) : PagingSource<Int, MovieEntity>

    //Добавить новую пользовательскую коллекцию
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addCollection(collection: UserCollectionEntity)

    //Удалить пользовательскую коллекцию, возвращает Int для обозначения успешности операции
    @Query("DELETE FROM user_collections WHERE collectionId = :collectionId AND isDefault = 0")
    fun deleteCollection(collectionId: Int) : Int

    //Переименовать пользовательскую коллекцию
    @Query("UPDATE user_collections SET collectionName = :newName WHERE collectionId = :collectionId")
    fun updateCollectionName(collectionId: Int, newName: String) : Int

    //Получить количество фильмов в каждой коллекции
    @Query("SELECT uc.collectionId, uc.collectionName, uc.isDefault, " +
            "COUNT(ucm.movieId) AS movieCount " +
            "FROM user_collections uc " +
            "LEFT JOIN user_collection_movies ucm ON uc.collectionId = ucm.collectionId " +
            "GROUP BY uc.collectionId, uc.collectionName, uc.isDefault")
    fun getCollectionsWithMovieCount(): Flow<List<CollectionWithCountDao>>

    @Query("DELETE FROM user_collection_movies WHERE collectionId = :collectionId")
    suspend fun deleteAllMoviesInCollection(collectionId: Int)

    data class CollectionWithCountDao(
        val collectionId: Int,
        val collectionName: String,
        val isDefault: Boolean,
        val movieCount: Int
    )
}