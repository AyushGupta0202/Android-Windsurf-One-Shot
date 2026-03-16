package spog.krsna.repforge.data.repository

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import spog.krsna.repforge.data.local.dao.ExerciseDao
import spog.krsna.repforge.data.local.entity.CachedExerciseEntity
import spog.krsna.repforge.data.remote.api.ExerciseApiService
import spog.krsna.repforge.data.remote.dto.ExerciseDto
import spog.krsna.repforge.domain.model.Exercise
import spog.krsna.repforge.domain.repository.ExerciseRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExerciseRepositoryImpl @Inject constructor(
    private val apiService: ExerciseApiService,
    private val exerciseDao: ExerciseDao,
    private val gson: Gson,
) : ExerciseRepository {

    private val listType = object : TypeToken<List<String>>() {}.type

    override suspend fun getExercises(offset: Int, limit: Int): List<Exercise> {
        return try {
            val response = apiService.getExercises(offset = offset, limit = limit)
            val exercises = response.data.map { it.toDomain() }
            exerciseDao.insertAll(exercises.map { it.toEntity() })
            exercises
        } catch (e: Exception) {
            exerciseDao.getAll(limit, offset).map { it.toDomain() }
        }
    }

    override suspend fun searchExercises(query: String, offset: Int, limit: Int): List<Exercise> {
        return try {
            apiService.searchExercises(query = query, offset = offset, limit = limit)
                .data.map { it.toDomain() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun filterExercises(
        offset: Int,
        limit: Int,
        muscles: String?,
        equipment: String?,
        bodyParts: String?,
    ): List<Exercise> {
        return try {
            apiService.filterExercises(
                offset = offset,
                limit = limit,
                muscles = muscles,
                equipment = equipment,
                bodyParts = bodyParts,
            ).data.map { it.toDomain() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun getExerciseById(exerciseId: String): Exercise? {
        val cached = exerciseDao.getById(exerciseId)
        if (cached != null) return cached.toDomain()
        return try {
            val response = apiService.getExerciseById(exerciseId)
            val exercise = response.data.toDomain()
            exerciseDao.insert(exercise.toEntity())
            exercise
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getBodyParts(): List<String> =
        try { apiService.getBodyParts().data.map { it.name } } catch (e: Exception) { emptyList() }

    override suspend fun getMuscles(): List<String> =
        try { apiService.getMuscles().data.map { it.name } } catch (e: Exception) { emptyList() }

    override suspend fun getEquipments(): List<String> =
        try { apiService.getEquipments().data.map { it.name } } catch (e: Exception) { emptyList() }

    private fun ExerciseDto.toDomain() = Exercise(
        exerciseId = exerciseId,
        name = name,
        gifUrl = gifUrl,
        targetMuscles = targetMuscles,
        bodyParts = bodyParts,
        equipments = equipments,
        secondaryMuscles = secondaryMuscles,
        instructions = instructions,
    )

    private fun Exercise.toEntity() = CachedExerciseEntity(
        exerciseId = exerciseId,
        name = name,
        gifUrl = gifUrl,
        targetMusclesJson = gson.toJson(targetMuscles),
        bodyPartsJson = gson.toJson(bodyParts),
        equipmentsJson = gson.toJson(equipments),
        secondaryMusclesJson = gson.toJson(secondaryMuscles),
        instructionsJson = gson.toJson(instructions),
    )

    private fun CachedExerciseEntity.toDomain() = Exercise(
        exerciseId = exerciseId,
        name = name,
        gifUrl = gifUrl,
        targetMuscles = gson.fromJson(targetMusclesJson, listType),
        bodyParts = gson.fromJson(bodyPartsJson, listType),
        equipments = gson.fromJson(equipmentsJson, listType),
        secondaryMuscles = gson.fromJson(secondaryMusclesJson, listType),
        instructions = gson.fromJson(instructionsJson, listType),
    )
}
