package spog.krsna.repforge.domain.usecase.exercise

import spog.krsna.repforge.domain.model.Exercise
import spog.krsna.repforge.domain.repository.ExerciseRepository
import javax.inject.Inject

class GetExerciseByIdUseCase @Inject constructor(
    private val repository: ExerciseRepository,
) {
    suspend operator fun invoke(exerciseId: String): Exercise? =
        repository.getExerciseById(exerciseId)
}
