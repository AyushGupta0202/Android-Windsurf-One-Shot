package spog.krsna.repforge.domain.usecase.workout

import kotlinx.coroutines.flow.Flow
import spog.krsna.repforge.domain.model.ProgramExercise
import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class GetProgramExercisesUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    operator fun invoke(programId: Long): Flow<List<ProgramExercise>> =
        repository.observeExercisesForProgram(programId)

    suspend fun once(programId: Long): List<ProgramExercise> =
        repository.getExercisesForProgram(programId)
}
