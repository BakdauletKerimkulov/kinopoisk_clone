package com.example.ui_search.mappers

import com.example.domain.utlis.MovieType
import com.example.ui_search.parcelizemodel.UiMovieType

fun UiMovieType.toMovieType(): MovieType {
    return when (this) {
        UiMovieType.FILM -> MovieType.FILM
        UiMovieType.TV_SHOW -> MovieType.TV_SHOW
        UiMovieType.TV_SERIES -> MovieType.TV_SERIES
        UiMovieType.MINI_SERIES -> MovieType.MINI_SERIES
        UiMovieType.ALL -> MovieType.ALL
    }
}
