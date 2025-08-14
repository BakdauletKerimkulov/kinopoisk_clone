package com.example.ui_search.mappers

import com.example.domain.utlis.SortType
import com.example.ui_search.parcelizemodel.UiSortType

fun SortType.toUiSortType(): UiSortType {
    return when (this) {
        SortType.RATING -> UiSortType.RATING
        SortType.NUM_VOTE -> UiSortType.NUM_VOTE
        SortType.YEAR -> UiSortType.YEAR
    }
}