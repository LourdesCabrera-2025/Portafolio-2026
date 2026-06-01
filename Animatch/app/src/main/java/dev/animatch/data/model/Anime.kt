package dev.animatch.data.model

data class Anime (
    val id: Int,
    val title: String,
    val imageUrl: String?,
    val score: Double?,
    val episodes: Int?,
    val duration: String?,
    val synopsis: String?,
    val trailerUrl: String?,
    val genres: List<String>,
    val themes: List<String>,
    val demographics: List<String>
)