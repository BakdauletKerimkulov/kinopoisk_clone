package com.example.ui_search.mappers

import com.example.domain.utlis.MovieType
import com.example.ui_search.parcelizemodel.UiMovieType

fun MovieType.toUiMovieType(): UiMovieType {
    return when (this) {
        MovieType.FILM -> UiMovieType.FILM
        MovieType.TV_SHOW -> UiMovieType.TV_SHOW
        MovieType.TV_SERIES -> UiMovieType.TV_SERIES
        MovieType.MINI_SERIES -> UiMovieType.MINI_SERIES
        MovieType.ALL -> UiMovieType.ALL
    }
}