package com.example.data.mappers

import com.example.domain.models.UserCollection
import com.example.local.dao.CollectionDao
import com.example.local.entity.UserCollectionEntity

fun UserCollectionEntity.toUserCollection(): UserCollection {
    return UserCollection(
        id = collectionId,
        collectionName = collectionName,
        isDefault = isDefault
    )
}

fun CollectionDao.CollectionWithCountDao.toUserCollection(): UserCollection {
    return UserCollection(
        id = collectionId,
        collectionName = collectionName,
        isDefault = isDefault,
        movieCount = movieCount
    )
}