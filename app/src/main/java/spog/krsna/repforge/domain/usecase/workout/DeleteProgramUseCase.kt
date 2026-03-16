package spog.krsna.repforge.domain.usecase.workout

import spog.krsna.repforge.domain.model.WorkoutProgram
import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class DeleteProgramUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(program: WorkoutProgram) = repository.deleteProgram(program)
}
