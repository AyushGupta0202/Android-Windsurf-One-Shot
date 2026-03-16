package spog.krsna.repforge.domain.usecase.exercise

import spog.krsna.repforge.domain.model.Exercise
import spog.krsna.repforge.domain.repository.ExerciseRepository
import javax.inject.Inject

class FilterExercisesUseCase @Inject constructor(
    private val repository: ExerciseRepository,
) {
    suspend operator fun invoke(
        offset: Int = 0,
        limit: Int = 25,
        muscles: String? = null,
        equipment: String? = null,
        bodyParts: String? = null,
    ): List<Exercise> = repository.filterExercises(offset, limit, muscles, equipment, bodyParts)
}
