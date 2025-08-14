package com.example.local.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.local.MovieDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext appContext: Context) : MovieDatabase {
        return Room.databaseBuilder(
            appContext,
            MovieDatabase::class.java,
            "MovieDatabase"
        ).addCallback(object : RoomDatabase.Callback(){
            override fun onCreate(db: SupportSQLiteDatabase) {
                db.execSQL("INSERT OR IGNORE INTO user_collections (collectionName, isDefault) VALUES ('Любимые', 1)")
                db.execSQL("INSERT OR IGNORE INTO user_collections (collectionName, isDefault) VALUES ('Хочу посмотреть', 1)")
                db.execSQL("INSERT OR IGNORE INTO user_collections (collectionName, isDefault) VALUES ('Просмотрено', 1)")
            }
        })
            .build()
    }

    @Provides
    fun provideMovieDao(database: MovieDatabase) = database.movieDao()

    @Provides
    fun provideCollectionDao(database: MovieDatabase) = database.userCollectionDao()
}