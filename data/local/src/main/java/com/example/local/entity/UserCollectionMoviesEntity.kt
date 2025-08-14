package com.example.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "user_collection_movies",
    primaryKeys = ["collectionId", "movieId"],
    indices = [Index(value = ["movieId"])],
    foreignKeys = [
        ForeignKey(
            entity = UserCollectionEntity::class,
            parentColumns = ["collectionId"],
            childColumns = ["collectionId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = MovieEntity::class,
            parentColumns = ["kinopoiskId"],
            childColumns = ["movieId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class UserCollectionMoviesEntity(
    val collectionId: Int,
    val movieId: Int
)