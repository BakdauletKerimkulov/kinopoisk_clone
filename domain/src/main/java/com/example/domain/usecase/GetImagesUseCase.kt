package com.example.domain.usecase

import com.example.domain.repository.ImageRepository
import com.example.domain.utlis.ImagesType
import javax.inject.Inject

class GetImagesUseCase @Inject constructor(
    private val repository: ImageRepository
) {
    operator fun invoke(id: Int, type: ImagesType) = repository.getImagesByMovieId(id, type.name)
}