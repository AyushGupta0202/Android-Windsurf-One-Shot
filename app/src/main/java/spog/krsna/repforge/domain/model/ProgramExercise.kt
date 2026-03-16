package spog.krsna.repforge.domain.model

data class ProgramExercise(
    val id: Long = 0,
    val programId: Long,
    val exerciseId: String,
    val sets: Int = 3,
    val reps: Int = 12,
    val restSeconds: Int = 60,
    val orderIndex: Int = 0,
    val exercise: Exercise? = null,
)
