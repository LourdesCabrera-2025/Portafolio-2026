package dev.animatch.data.api.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetAnimesReponseDTO (
    val page: Int,
    val results: List<AnimeDTO>,
    @SerialName("total_pages") val totalPages:Int,
    @SerialName("total_results") val totalResults: Int
)