package com.example.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.local.dao.MoviesDao
import com.example.local.dao.CollectionDao
import com.example.local.entity.Converters
import com.example.local.entity.CountryEntity
import com.example.local.entity.GenreEntity
import com.example.local.entity.MovieEntity
import com.example.local.entity.UserCollectionEntity
import com.example.local.entity.UserCollectionMoviesEntity

@Database(
    entities = [
        MovieEntity::class,
        UserCollectionEntity::class,
        UserCollectionMoviesEntity::class,
        CountryEntity::class,
        GenreEntity::class
    ], version = 1, exportSchema = false
)
@TypeConverters(Converters::class)
abstract class MovieDatabase : RoomDatabase() {
    abstract fun movieDao(): MoviesDao

    abstract fun userCollectionDao(): CollectionDao
}