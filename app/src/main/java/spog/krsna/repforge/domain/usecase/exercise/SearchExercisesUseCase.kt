package spog.krsna.repforge.domain.usecase.exercise

import spog.krsna.repforge.domain.model.Exercise
import spog.krsna.repforge.domain.repository.ExerciseRepository
import javax.inject.Inject

class SearchExercisesUseCase @Inject constructor(
    private val repository: ExerciseRepository,
) {
    suspend operator fun invoke(query: String, offset: Int = 0, limit: Int = 25): List<Exercise> =
        repository.searchExercises(query, offset, limit)
}
