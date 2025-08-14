package com.example.domain.models

data class Genre(
    override val id: Int?,
    val genre: String
) : SelectableItem {
    override val name: String
        get() = genre
}