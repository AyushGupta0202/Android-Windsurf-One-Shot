package spog.krsna.repforge.domain.model

data class WorkoutSession(
    val id: Long = 0,
    val programId: Long,
    val startedAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null,
    val isCompleted: Boolean = false,
)
