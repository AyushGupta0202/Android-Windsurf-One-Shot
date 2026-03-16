package spog.krsna.repforge.ui.screens.browser

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import spog.krsna.repforge.domain.model.Exercise
import spog.krsna.repforge.domain.usecase.exercise.FilterExercisesUseCase
import spog.krsna.repforge.domain.usecase.exercise.GetBodyPartsUseCase
import spog.krsna.repforge.domain.usecase.exercise.GetEquipmentsUseCase
import spog.krsna.repforge.domain.usecase.exercise.GetExercisesUseCase
import spog.krsna.repforge.domain.usecase.exercise.GetMusclesUseCase
import spog.krsna.repforge.domain.usecase.exercise.SearchExercisesUseCase
import spog.krsna.repforge.domain.usecase.workout.AddExerciseToProgramUseCase
import javax.inject.Inject

private const val PAGE_SIZE = 20

@HiltViewModel
class ExerciseBrowserViewModel @Inject constructor(
    private val getExercisesUseCase: GetExercisesUseCase,
    private val searchExercisesUseCase: SearchExercisesUseCase,
    private val filterExercisesUseCase: FilterExercisesUseCase,
    private val getBodyPartsUseCase: GetBodyPartsUseCase,
    private val getMusclesUseCase: GetMusclesUseCase,
    private val getEquipmentsUseCase: GetEquipmentsUseCase,
    private val addExerciseToProgramUseCase: AddExerciseToProgramUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ExerciseBrowserState())
    val state: StateFlow<ExerciseBrowserState> = _state.asStateFlow()

    private val _effect = Channel<ExerciseBrowserEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    private var programId: Long = 0L
    private var currentOffset = 0
    private var searchJob: Job? = null

    fun onEvent(event: ExerciseBrowserEvent) {
        when (event) {
            is ExerciseBrowserEvent.Load -> {
                programId = event.programId
                loadFilters()
                fetch(reset = true)
            }
            is ExerciseBrowserEvent.SearchChanged -> {
                _state.value = _state.value.copy(searchQuery = event.query)
                searchJob?.cancel()
                searchJob = viewModelScope.launch {
                    delay(400L)
                    fetch(reset = true)
                }
            }
            ExerciseBrowserEvent.Search -> {
                searchJob?.cancel()
                fetch(reset = true)
            }
            is ExerciseBrowserEvent.FilterBodyPart -> {
                _state.value = _state.value.copy(
                    selectedBodyPart = event.bodyPart,
                    selectedMuscle   = null,
                    selectedEquipment = null,
                )
                fetch(reset = true)
            }
            is ExerciseBrowserEvent.FilterMuscle -> {
                _state.value = _state.value.copy(
                    selectedMuscle    = event.muscle,
                    selectedBodyPart  = null,
                    selectedEquipment = null,
                )
                fetch(reset = true)
            }
            is ExerciseBrowserEvent.FilterEquipment -> {
                _state.value = _state.value.copy(
                    selectedEquipment = event.equipment,
                    selectedBodyPart  = null,
                    selectedMuscle    = null,
                )
                fetch(reset = true)
            }
            ExerciseBrowserEvent.LoadMore -> {
                if (!_state.value.isLoadingMore && _state.value.canLoadMore) fetch(reset = false)
            }
            is ExerciseBrowserEvent.AddExercise -> addExercise(event.exercise)
        }
    }

    private fun loadFilters() {
        viewModelScope.launch {
            val bodyParts  = getBodyPartsUseCase()
            val muscles    = getMusclesUseCase()
            val equipments = getEquipmentsUseCase()
            _state.value = _state.value.copy(
                bodyParts  = bodyParts,
                muscles    = muscles,
                equipments = equipments,
            )
        }
    }

    private fun fetch(reset: Boolean) {
        if (reset) currentOffset = 0
        viewModelScope.launch {
            _state.value = if (reset)
                _state.value.copy(isLoading = true, error = null)
            else
                _state.value.copy(isLoadingMore = true)

            try {
                val s = _state.value
                val results: List<Exercise> = when {
                    s.searchQuery.isNotBlank() ->
                        searchExercisesUseCase(s.searchQuery, currentOffset, PAGE_SIZE)
                    s.selectedBodyPart != null || s.selectedMuscle != null || s.selectedEquipment != null ->
                        filterExercisesUseCase(
                            offset     = currentOffset,
                            limit      = PAGE_SIZE,
                            muscles    = s.selectedMuscle,
                            equipment  = s.selectedEquipment,
                            bodyParts  = s.selectedBodyPart,
                        )
                    else -> getExercisesUseCase(currentOffset, PAGE_SIZE)
                }
                currentOffset += results.size
                _state.value = _state.value.copy(
                    exercises     = if (reset) results else _state.value.exercises + results,
                    isLoading     = false,
                    isLoadingMore = false,
                    canLoadMore   = results.size == PAGE_SIZE,
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading     = false,
                    isLoadingMore = false,
                    error         = e.message,
                )
            }
        }
    }

    private fun addExercise(exercise: Exercise) {
        if (programId == 0L) return
        viewModelScope.launch {
            val count = _state.value.addedExerciseIds.size
            addExerciseToProgramUseCase(
                programId  = programId,
                exerciseId = exercise.exerciseId,
                orderIndex = count,
            )
            _state.value = _state.value.copy(
                addedExerciseIds = _state.value.addedExerciseIds + exercise.exerciseId
            )
        }
    }
}
