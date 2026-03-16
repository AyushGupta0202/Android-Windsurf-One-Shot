package spog.krsna.repforge.ui.screens.active

import spog.krsna.repforge.domain.model.Exercise
import spog.krsna.repforge.domain.model.ProgramExercise

data class ActiveSessionState(
    val exercises: List<ProgramExercise> = emptyList(),
    val exerciseDetails: Map<String, Exercise> = emptyMap(),
    val completedSets: Map<String, Int> = emptyMap(),
    val currentIndex: Int = 0,
    val isLoading: Boolean = true,
    val isFinished: Boolean = false,
)

sealed interface ActiveSessionEvent {
    data class Load(val sessionId: Long, val programId: Long) : ActiveSessionEvent
    data class CompleteSet(
        val exerciseId: String,
        val setNumber: Int,
        val reps: Int,
        val weightKg: Float,
    ) : ActiveSessionEvent
    data object NextExercise : ActiveSessionEvent
    data object PreviousExercise : ActiveSessionEvent
    data object FinishSession : ActiveSessionEvent
}

sealed interface ActiveSessionEffect {
    data object NavigateHome : ActiveSessionEffect
    data object NavigateBack : ActiveSessionEffect
}
