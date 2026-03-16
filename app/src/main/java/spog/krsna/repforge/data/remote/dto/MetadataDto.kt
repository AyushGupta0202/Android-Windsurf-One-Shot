package spog.krsna.repforge.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MetadataDto(
    @SerializedName("totalExercises") val totalExercises: Int,
    @SerializedName("totalPages")     val totalPages: Int,
    @SerializedName("currentPage")    val currentPage: Int,
    @SerializedName("previousPage")   val previousPage: String?,
    @SerializedName("nextPage")       val nextPage: String?,
)
