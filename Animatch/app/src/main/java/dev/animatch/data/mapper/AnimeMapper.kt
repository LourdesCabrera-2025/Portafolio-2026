package dev.animatch.data.mapper

import dev.animatch.data.api.dto.AnimeDTO
import dev.animatch.data.api.dto.AnimeGeneralDTO
import dev.animatch.data.model.Anime



fun AnimeDTO.toModel() : Anime {
    return Anime (
        id = malId,
        title = title,
        imageUrl = images?.jpg?.imageUrl,
        score = score,
        episodes = episodes,
        duration = duration,
        synopsis = synopsis,
        trailerUrl = trailer?.embedUrl,
        genres = genres.mapNotNull { it.name },
        themes = themes.mapNotNull { it.name },
        demographics = demographics.mapNotNull { it.name
        }
    )
}