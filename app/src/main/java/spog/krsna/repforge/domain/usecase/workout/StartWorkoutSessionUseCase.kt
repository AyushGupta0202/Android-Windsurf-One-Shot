package spog.krsna.repforge.domain.usecase.workout

import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class StartWorkoutSessionUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(programId: Long): Long = repository.startSession(programId)
}
