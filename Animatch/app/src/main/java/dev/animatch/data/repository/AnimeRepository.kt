package dev.animatch.data.repository


import dev.animatch.data.model.Anime


interface AnimeRepository {
    suspend fun getAnimes() : Result<List<Anime>>
    suspend fun getAnimeById(id: Int): Result<Anime>
}