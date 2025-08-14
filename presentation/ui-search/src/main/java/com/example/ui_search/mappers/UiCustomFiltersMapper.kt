package com.example.ui_search.mappers

import com.example.domain.utlis.CustomFilters
import com.example.ui_search.parcelizemodel.UiCustomFilters

fun UiCustomFilters.toCustomFilters(): CustomFilters {
    return CustomFilters(
        genres = genres,
        countries = countries,
        order = order.toSortType(),
        type = type.toMovieType(),
        ratingFrom = ratingFrom,
        ratingTo = ratingTo,
        yearFrom = yearFrom,
        yearTo = yearTo,
        imdbId = imdbId,
        keyword = keyword
    )
}