package com.example.ui_search.parcelizemodel

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UiCustomFilters(
    val genres: Int? = null,
    val countries: Int? = null,
    val order: UiSortType = UiSortType.RATING,
    val type: UiMovieType = UiMovieType.ALL,
    val ratingFrom: Int = 0,
    val ratingTo: Int = 10,
    val yearFrom: Int = 1000,
    val yearTo: Int = 3000,
    val imdbId: String? = null,
    val keyword: String? = null
) : Parcelable