package spog.krsna.repforge.domain.usecase.workout

import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class FinishWorkoutSessionUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(sessionId: Long) = repository.finishSession(sessionId)
}
