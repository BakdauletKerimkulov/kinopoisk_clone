package com.example.data.repository


import androidx.paging.PagingData
import com.example.domain.models.Image
import com.example.domain.repository.ImageRepository
import com.example.data.remoterepository.IRemoteImagesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ImageRepositoryImpl @Inject constructor(
    private val repository: IRemoteImagesRepository
) : ImageRepository {
    override fun getImagesByMovieId(movieId: Int, type: String): Flow<PagingData<Image>> {
        return repository.getImages(movieId, type)
    }
}