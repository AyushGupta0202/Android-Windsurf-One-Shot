package spog.krsna.repforge.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ExerciseDto(
    @SerializedName("exerciseId")      val exerciseId: String,
    @SerializedName("name")            val name: String,
    @SerializedName("gifUrl")          val gifUrl: String,
    @SerializedName("targetMuscles")   val targetMuscles: List<String>,
    @SerializedName("bodyParts")       val bodyParts: List<String>,
    @SerializedName("equipments")      val equipments: List<String>,
    @SerializedName("secondaryMuscles") val secondaryMuscles: List<String>,
    @SerializedName("instructions")    val instructions: List<String>,
)
