package spog.krsna.repforge.domain.model

data class SessionSet(
    val id: Long = 0,
    val sessionId: Long,
    val exerciseId: String,
    val setNumber: Int,
    val repsCompleted: Int = 0,
    val weightKg: Float = 0f,
    val completedAt: Long = System.currentTimeMillis(),
)
