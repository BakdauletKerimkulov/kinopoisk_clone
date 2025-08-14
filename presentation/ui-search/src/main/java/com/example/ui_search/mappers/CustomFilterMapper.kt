package com.example.ui_search.mappers

import com.example.domain.utlis.CustomFilters
import com.example.ui_search.parcelizemodel.UiCustomFilters

fun CustomFilters.toUiCustomFilters(): UiCustomFilters {
    return UiCustomFilters(
        genres = genres,
        countries = countries,
        order = order.toUiSortType(),
        type = type.toUiMovieType(),
        ratingFrom = ratingFrom,
        ratingTo = ratingTo,
        yearFrom = yearFrom,
        yearTo = yearTo,
        imdbId = imdbId,
        keyword = keyword
    )
}