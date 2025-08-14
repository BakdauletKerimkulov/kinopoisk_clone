package com.example.ui_search.parcelizemodel

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
enum class UiSortType : Parcelable {
    RATING, NUM_VOTE, YEAR
}