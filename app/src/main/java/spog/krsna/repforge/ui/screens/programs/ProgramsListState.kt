package spog.krsna.repforge.ui.screens.programs

import spog.krsna.repforge.domain.model.WorkoutProgram

data class ProgramsListState(
    val programs: List<WorkoutProgram> = emptyList(),
    val exerciseCounts: Map<Long, Int> = emptyMap(),
    val isLoading: Boolean = true,
)

sealed interface ProgramsListEvent {
    data object Load : ProgramsListEvent
    data class ProgramClick(val programId: Long) : ProgramsListEvent
    data object CreateNew : ProgramsListEvent
    data class DeleteProgram(val program: WorkoutProgram) : ProgramsListEvent
}

sealed interface ProgramsListEffect {
    data class NavigateToDetail(val programId: Long) : ProgramsListEffect
    data object NavigateToBuilder : ProgramsListEffect
    data object NavigateBack : ProgramsListEffect
}
