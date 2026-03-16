package spog.krsna.repforge.data.remote.api

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import spog.krsna.repforge.data.remote.dto.ExerciseListResponseDto
import spog.krsna.repforge.data.remote.dto.FilterListResponseDto
import spog.krsna.repforge.data.remote.dto.SingleExerciseResponseDto

interface ExerciseApiService {

    @GET("api/v1/exercises")
    suspend fun getExercises(
        @Query("offset")    offset: Int = 0,
        @Query("limit")     limit: Int = 25,
        @Query("search")    search: String = "",
        @Query("sortBy")    sortBy: String = "name",
        @Query("sortOrder") sortOrder: String = "asc",
    ): ExerciseListResponseDto

    @GET("api/v1/exercises/search")
    suspend fun searchExercises(
        @Query("q")         query: String,
        @Query("offset")    offset: Int = 0,
        @Query("limit")     limit: Int = 25,
        @Query("threshold") threshold: Float = 0.3f,
    ): ExerciseListResponseDto

    @GET("api/v1/exercises/filter")
    suspend fun filterExercises(
        @Query("offset")    offset: Int = 0,
        @Query("limit")     limit: Int = 25,
        @Query("search")    search: String? = null,
        @Query("muscles")   muscles: String? = null,
        @Query("equipment") equipment: String? = null,
        @Query("bodyParts") bodyParts: String? = null,
        @Query("sortBy")    sortBy: String = "name",
        @Query("sortOrder") sortOrder: String = "asc",
    ): ExerciseListResponseDto

    @GET("api/v1/exercises/{exerciseId}")
    suspend fun getExerciseById(
        @Path("exerciseId") exerciseId: String,
    ): SingleExerciseResponseDto

    @GET("api/v1/bodyparts/{bodyPartName}/exercises")
    suspend fun getExercisesByBodyPart(
        @Path("bodyPartName") bodyPartName: String,
        @Query("offset")      offset: Int = 0,
        @Query("limit")       limit: Int = 25,
    ): ExerciseListResponseDto

    @GET("api/v1/muscles/{muscleName}/exercises")
    suspend fun getExercisesByMuscle(
        @Path("muscleName")        muscleName: String,
        @Query("offset")           offset: Int = 0,
        @Query("limit")            limit: Int = 25,
        @Query("includeSecondary") includeSecondary: Boolean = false,
    ): ExerciseListResponseDto

    @GET("api/v1/equipments/{equipmentName}/exercises")
    suspend fun getExercisesByEquipment(
        @Path("equipmentName") equipmentName: String,
        @Query("offset")       offset: Int = 0,
        @Query("limit")        limit: Int = 25,
    ): ExerciseListResponseDto

    @GET("api/v1/bodyparts")
    suspend fun getBodyParts(): FilterListResponseDto

    @GET("api/v1/muscles")
    suspend fun getMuscles(): FilterListResponseDto

    @GET("api/v1/equipments")
    suspend fun getEquipments(): FilterListResponseDto
}
