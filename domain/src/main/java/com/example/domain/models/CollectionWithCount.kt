package com.example.domain.models

data class CollectionWithCount(
    val collectionId: Int,
    val collectionName: String,
    val isDefault: Boolean,
    val movieCount: Int
)