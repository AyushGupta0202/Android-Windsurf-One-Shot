package spog.krsna.repforge.domain.repository

import spog.krsna.repforge.domain.model.Exercise

interface ExerciseRepository {
    suspend fun getExercises(offset: Int, limit: Int): List<Exercise>
    suspend fun searchExercises(query: String, offset: Int, limit: Int): List<Exercise>
    suspend fun filterExercises(
        offset: Int,
        limit: Int,
        muscles: String?,
        equipment: String?,
        bodyParts: String?,
    ): List<Exercise>
    suspend fun getExerciseById(exerciseId: String): Exercise?
    suspend fun getBodyParts(): List<String>
    suspend fun getMuscles(): List<String>
    suspend fun getEquipments(): List<String>
}
