package spog.krsna.repforge.domain.usecase.workout

import spog.krsna.repforge.domain.model.ProgramExercise
import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject

class AddExerciseToProgramUseCase @Inject constructor(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(
        programId: Long,
        exerciseId: String,
        sets: Int = 3,
        reps: Int = 12,
        restSeconds: Int = 60,
        orderIndex: Int = 0,
    ): Long = repository.addExerciseToProgram(
        ProgramExercise(
            programId = programId,
            exerciseId = exerciseId,
            sets = sets,
            reps = reps,
            restSeconds = restSeconds,
            orderIndex = orderIndex,
        )
    )
}
