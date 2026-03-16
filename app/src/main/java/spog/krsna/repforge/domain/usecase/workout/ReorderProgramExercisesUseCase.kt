package spog.krsna.repforge.domain.usecase.workout

import spog.krsna.repforge.domain.model.ProgramExercise
import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class ReorderProgramExercisesUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(programId: Long, ordered: List<ProgramExercise>) =
        repository.reorderProgramExercises(programId, ordered)
}
