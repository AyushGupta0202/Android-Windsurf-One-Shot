package spog.krsna.repforge.ui.screens.detail

import spog.krsna.repforge.domain.model.Exercise
import spog.krsna.repforge.domain.model.ProgramExercise
import spog.krsna.repforge.domain.model.WorkoutProgram

data class ProgramDetailState(
    val program: WorkoutProgram? = null,
    val exercises: List<ProgramExercise> = emptyList(),
    val exerciseDetails: Map<String, Exercise> = emptyMap(),
    val isLoading: Boolean = true,
)

sealed interface ProgramDetailEvent {
    data class Load(val programId: Long) : ProgramDetailEvent
    data object StartSession : ProgramDetailEvent
    data class AddExercise(val currentCount: Int) : ProgramDetailEvent
    data class RemoveExercise(val programExerciseId: Long) : ProgramDetailEvent
    data class Reorder(val from: Int, val to: Int) : ProgramDetailEvent
}

sealed interface ProgramDetailEffect {
    data class NavigateToSession(val sessionId: Long) : ProgramDetailEffect
    data class NavigateToExerciseBrowser(val count: Int) : ProgramDetailEffect
    data object NavigateBack : ProgramDetailEffect
}
