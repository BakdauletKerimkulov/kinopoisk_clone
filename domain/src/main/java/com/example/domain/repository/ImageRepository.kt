package com.example.domain.repository

import androidx.paging.PagingData
import com.example.domain.models.Image
import kotlinx.coroutines.flow.Flow

interface ImageRepository {
    fun getImagesByMovieId(movieId: Int, type: String): Flow<PagingData<Image>>
}