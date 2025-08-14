package com.example.ui_home.utils

data class GenreFilter(
    val id: Int,
    val genre: String
)

data class CountryFilter(
    val id: Int,
    val country: String
)

val genres = listOf(
    GenreFilter(1, "триллер"),
    GenreFilter(2, "драма"),
    GenreFilter(3, "криминал"),
    GenreFilter(4, "мелодрама"),
    GenreFilter(5, "детектив"),
    GenreFilter(6, "фантастика"),
    GenreFilter(7, "приключения"),
    GenreFilter(8, "биография"),
    GenreFilter(11, "боевик"),
    GenreFilter(12, "фэнтези"),
    GenreFilter(13, "комедия"),
    GenreFilter(15, "история"),
    GenreFilter(16, "музыка"),
    GenreFilter(17, "ужасы"),
    GenreFilter(18, "мультфильм"),
)

val countries = listOf(
    CountryFilter(1, "США"),
    CountryFilter(2, "Швейцария"),
    CountryFilter(3, "Франция"),
    CountryFilter(4, "Польша"),
    CountryFilter(5, "Великобритания"),
    CountryFilter(6, "Швеция"),
    CountryFilter(7, "Индия"),
    CountryFilter(8, "Испания"),
    CountryFilter(9, "Германия"),
    CountryFilter(10, "Италия"),
    CountryFilter(11, "Гонконг"),
    CountryFilter(13, "Австралия"),
    CountryFilter(14, "Канада"),
    CountryFilter(16, "Япония"),
    CountryFilter(34, "Россия")
)