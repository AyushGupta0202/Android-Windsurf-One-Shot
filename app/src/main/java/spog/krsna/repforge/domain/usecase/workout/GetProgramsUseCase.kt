package spog.krsna.repforge.domain.usecase.workout

import kotlinx.coroutines.flow.Flow
import spog.krsna.repforge.domain.model.WorkoutProgram
import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class GetProgramsUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    operator fun invoke(): Flow<List<WorkoutProgram>> = repository.getPrograms()
}
