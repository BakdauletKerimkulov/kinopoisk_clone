package com.example.ui_search.parcelizemodel

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
enum class UiMovieType : Parcelable {
    FILM, TV_SHOW, TV_SERIES, MINI_SERIES, ALL
}