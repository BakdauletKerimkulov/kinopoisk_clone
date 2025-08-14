package com.example.data.mappers

import com.example.domain.models.Film
import com.example.domain.models.Person
import com.example.domain.models.Spouce
import com.example.network.models.FilmDto
import com.example.network.models.PersonDto
import com.example.network.models.SpouceDto

fun PersonDto.toPerson() : Person {
    return Person(
        personId = personId,
        webUrl = webUrl,
        nameRu = nameRu,
        nameEn = nameEn,
        sex = sex,
        posterUrl = posterUrl,
        growth = growth,
        birthday = birthday,
        death = death,
        age = age,
        birthplace = birthplace,
        deathplace = deathplace,
        hasAwards = hasAwards,
        profession = profession,
        facts = facts,
        spouces = spouces.map { it.toSpouce() },
        films = films.map { it.toFilm() }
    )
}

fun SpouceDto.toSpouce() : Spouce {
    return Spouce(
        personId = personId,
        name = name,
        divorced = divorced,
        divorcedReason = divorcedReason,
        sex = sex,
        children = children,
        webUrl = webUrl,
        relation = relation
    )
}

fun FilmDto.toFilm() : Film {
    return Film(
        filmId = filmId,
        nameRu = nameRu,
        nameEn = nameEn,
        rating = rating,
        general = general,
        description = description,
        professionKey = professionKey
    )
}

