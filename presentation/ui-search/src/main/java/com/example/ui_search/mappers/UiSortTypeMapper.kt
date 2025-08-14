package com.example.ui_search.mappers

import com.example.domain.utlis.SortType
import com.example.ui_search.parcelizemodel.UiSortType

fun UiSortType.toSortType(): SortType {
    return when (this) {
        UiSortType.RATING -> SortType.RATING
        UiSortType.NUM_VOTE -> SortType.NUM_VOTE
        UiSortType.YEAR -> SortType.YEAR
    }
}