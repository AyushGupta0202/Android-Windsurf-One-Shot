package spog.krsna.repforge.domain.usecase.workout

import spog.krsna.repforge.domain.model.WorkoutProgram
import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class CreateProgramUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(name: String, description: String = ""): Long =
        repository.createProgram(WorkoutProgram(name = name, description = description))
}
