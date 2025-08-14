package com.example.data.mappers

import com.example.domain.models.Similar
import com.example.network.models.SimilarDto

fun SimilarDto.toSimilar() : Similar {
    return Similar(filmId, nameRu, nameEn, nameOriginal, posterUrl, posterUrlPreview, relationType)
}

//Замаппить SimilarDto в Movie