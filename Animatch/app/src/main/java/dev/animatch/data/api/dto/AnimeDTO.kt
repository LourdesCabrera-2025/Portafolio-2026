package dev.animatch.data.api.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AnimeFullResponse(
    val data: AnimeDTO
)

@Serializable
data class AnimeDTO(
    @SerialName("mal_id")
    val malId: Int,

    val url: String? = null,

    val images: AnimeImagesDTO? = null,

    val title: String,

    @SerialName("title_english")
    val titleEnglish: String? = null,

    @SerialName("title_japanese")
    val titleJapanese: String? = null,

    val type: String? = null,

    val trailer: AnimeYoutubeDTO? = null,

    val episodes: Int ? = null,

    val  status : String ? = null,

    val duration: String ? = null,

    val score : Double ? = null,

    val rank : Int ? = null,

    val synopsis : String? = null,

    val year: Int ? = null,

    val studios : List<AnimeGeneralDTO> = emptyList(),

    val genres : List<AnimeGeneralDTO> = emptyList(),

    val themes : List<AnimeGeneralDTO> = emptyList(),

    val demographics: List<AnimeGeneralDTO> = emptyList()

)

@Serializable
data class  AnimeImagesDTO(
    val jpg: AnimeImageDTO ? = null,
    val webp :  AnimeImageDTO ?  = null
)

@Serializable
data class AnimeImageDTO(
    @SerialName("image_url")
    val imageUrl: String? = null,

    @SerialName("small_image_url")
    val smallImageUrl: String? = null,

    @SerialName("large_image_url")
    val largeImageUrl: String? = null
)

@Serializable
data class AnimeYoutubeDTO(
    @SerialName("youtube_id")
    val youtubeId : String? = null,

    val url: String? = null,

    @SerialName("embed_url")
    val embedUrl : String ? = null
)

@Serializable
data class AnimeGeneralDTO(
    @SerialName("mal_id")
    val malId: Int? = null,

    val type: String? = null,

    val name: String ? = null,

    val url: String? = null,
)

