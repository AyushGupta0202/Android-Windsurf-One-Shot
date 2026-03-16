package spog.krsna.repforge.ui.screens.browser

import spog.krsna.repforge.domain.model.Exercise

data class ExerciseBrowserState(
    val exercises: List<Exercise> = emptyList(),
    val searchQuery: String = "",
    val bodyParts: List<String> = emptyList(),
    val muscles: List<String> = emptyList(),
    val equipments: List<String> = emptyList(),
    val selectedBodyPart: String? = null,
    val selectedMuscle: String? = null,
    val selectedEquipment: String? = null,
    val isLoading: Boolean = true,
    val isLoadingMore: Boolean = false,
    val canLoadMore: Boolean = true,
    val addedExerciseIds: Set<String> = emptySet(),
    val error: String? = null,
)

sealed interface ExerciseBrowserEvent {
    data class Load(val programId: Long, val currentCount: Int) : ExerciseBrowserEvent
    data class SearchChanged(val query: String) : ExerciseBrowserEvent
    data object Search : ExerciseBrowserEvent
    data class FilterBodyPart(val bodyPart: String?) : ExerciseBrowserEvent
    data class FilterMuscle(val muscle: String?) : ExerciseBrowserEvent
    data class FilterEquipment(val equipment: String?) : ExerciseBrowserEvent
    data object LoadMore : ExerciseBrowserEvent
    data class AddExercise(val exercise: Exercise) : ExerciseBrowserEvent
}

sealed interface ExerciseBrowserEffect {
    data object NavigateBack : ExerciseBrowserEffect
}
