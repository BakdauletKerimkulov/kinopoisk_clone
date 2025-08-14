package com.example.domain.models

data class UserCollection(
    val id: Int,
    val collectionName: String,
    val isDefault: Boolean,
    val movieCount: Int = 0
)