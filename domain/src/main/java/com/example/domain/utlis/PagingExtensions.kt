package com.example.domain.utlis

import androidx.paging.PagingData
import androidx.paging.map

fun <T : Any, R : Any> PagingData<T>.mapAsync(
    transform: suspend (T) -> R
): PagingData<R> = map { transform(it) }