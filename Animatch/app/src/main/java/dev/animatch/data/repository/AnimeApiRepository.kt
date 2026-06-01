package dev.animatch.data.repository

import android.util.Log
import dev.animatch.data.api.JikanClient
import dev.animatch.data.api.dto.AnimeDTO
import dev.animatch.data.api.dto.GetAnimesReponseDTO
import dev.animatch.data.mapper.toModel
import dev.animatch.data.model.Anime
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class AnimeApiRepository : AnimeRepository {

    override suspend fun  getAnimes() : Result<List<Anime>> {
        try {
            val response : GetAnimesReponseDTO = JikanClient.client
                .get("top/anime") {
                    parameter("page", 1)
                }
                .body()

            return Result.success(response.results.map { apiAnime -> apiAnime.toModel() })
        } catch (e: Exception) {
            Log.e("AnimeApiRepository", "Error al obtener animes: ${e.message}")
            return Result.failure(e)
        }
    }

    override suspend fun getAnimeById(id: Int): Result<Anime> {
        try {
            val response : AnimeDTO = JikanClient.client
                .get("anime/{id}")
                .body()

            return Result.success(response.toModel())
        }catch (e: Exception) {
            Log.e("AnimeApiRepository", "Error al obtener el anime: ${e.message}")
            return Result.failure(e)
        }
    }
}