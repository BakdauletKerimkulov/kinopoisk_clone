package com.example.domain.models

data class Country(
    override val id: Int?,
    val country: String
) : SelectableItem {
    override val name: String
        get() = country
}