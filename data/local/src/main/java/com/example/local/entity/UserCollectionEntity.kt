package com.example.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "user_collections",
    indices = [Index(value = ["collectionName"], unique = true)]
)
data class UserCollectionEntity(
    @PrimaryKey(autoGenerate = true) val collectionId: Int = 0,
    val collectionName: String,
    val isDefault: Boolean = false
)