package spog.krsna.repforge.domain.usecase.workout

import spog.krsna.repforge.domain.model.SessionSet
import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class CompleteSetUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(
        sessionId: Long,
        exerciseId: String,
        setNumber: Int,
        repsCompleted: Int,
        weightKg: Float = 0f,
    ): Long = repository.completeSet(
        SessionSet(
            sessionId = sessionId,
            exerciseId = exerciseId,
            setNumber = setNumber,
            repsCompleted = repsCompleted,
            weightKg = weightKg,
        )
    )
}
