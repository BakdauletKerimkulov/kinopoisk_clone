package com.example.network.mappers

import com.example.domain.models.Episode
import com.example.domain.models.Season
import com.example.network.models.EpisodeDto
import com.example.network.models.SeasonDto

fun SeasonDto.toSeason() : Season {
    return Season(number, episodes.map { it.toEpisode() })
}

fun EpisodeDto.toEpisode() : Episode {
    return Episode(seasonNumber, episodeNumber, nameRu, nameEn, synopsis, releaseDate)
}