package spog.krsna.repforge.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ExerciseListResponseDto(
    @SerializedName("success")  val success: Boolean,
    @SerializedName("metadata") val metadata: MetadataDto,
    @SerializedName("data")     val data: List<ExerciseDto>,
)

data class SingleExerciseResponseDto(
    @SerializedName("success") val success: Boolean,
    @SerializedName("data")    val data: ExerciseDto,
)

data class FilterNameDto(
    @SerializedName("name") val name: String,
)

data class FilterListResponseDto(
    @SerializedName("success") val success: Boolean,
    @SerializedName("data")    val data: List<FilterNameDto>,
)
