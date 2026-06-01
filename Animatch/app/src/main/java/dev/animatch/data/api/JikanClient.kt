package dev.animatch.data.api

import android.util.Log
import io.ktor.client.*
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object JikanClient {
    private const val BASE_URL = "https://api.jikan.moe/v4/"

    val client = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                })
        }

        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    Log.d("JikanClient", message)
                }
            }
            level = LogLevel.ALL
        }

        defaultRequest {
            url(BASE_URL)
        }
    }
}