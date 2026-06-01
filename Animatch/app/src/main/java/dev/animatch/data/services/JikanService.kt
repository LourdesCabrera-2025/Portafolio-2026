package dev.animatch.data.services

import dev.animatch.data.api.JikanClient
import dev.animatch.data.api.dto.AnimeFullResponse
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class  JikanService {

    suspend fun searchAnime(query: String): AnimeFullResponse {
        return JikanClient.client
            .get("anime") {
                parameter("q", query)
            }
            .body()
    }
}