package spog.krsna.repforge.domain.usecase.workout

import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class RemoveExerciseFromProgramUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(programExerciseId: Long) =
        repository.removeExerciseFromProgram(programExerciseId)
}
