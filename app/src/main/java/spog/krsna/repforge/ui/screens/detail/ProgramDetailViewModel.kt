package spog.krsna.repforge.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import spog.krsna.repforge.domain.usecase.exercise.GetExerciseByIdUseCase
import spog.krsna.repforge.domain.usecase.workout.GetProgramByIdUseCase
import spog.krsna.repforge.domain.usecase.workout.GetProgramExercisesUseCase
import spog.krsna.repforge.domain.usecase.workout.RemoveExerciseFromProgramUseCase
import spog.krsna.repforge.domain.usecase.workout.ReorderProgramExercisesUseCase
import spog.krsna.repforge.domain.usecase.workout.StartWorkoutSessionUseCase
import javax.inject.Inject

@HiltViewModel
class ProgramDetailViewModel @Inject constructor(
    private val getProgramByIdUseCase: GetProgramByIdUseCase,
    private val getProgramExercisesUseCase: GetProgramExercisesUseCase,
    private val getExerciseByIdUseCase: GetExerciseByIdUseCase,
    private val removeExerciseFromProgramUseCase: RemoveExerciseFromProgramUseCase,
    private val reorderProgramExercisesUseCase: ReorderProgramExercisesUseCase,
    private val startWorkoutSessionUseCase: StartWorkoutSessionUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProgramDetailState())
    val state: StateFlow<ProgramDetailState> = _state.asStateFlow()

    private val _effect = Channel<ProgramDetailEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    private var programId: Long = 0L

    fun onEvent(event: ProgramDetailEvent) {
        when (event) {
            is ProgramDetailEvent.Load -> {
                programId = event.programId
                loadProgram()
                observeExercises()
            }
            ProgramDetailEvent.StartSession -> startSession()
            is ProgramDetailEvent.AddExercise -> viewModelScope.launch {
                _effect.send(ProgramDetailEffect.NavigateToExerciseBrowser(event.currentCount))
            }
            is ProgramDetailEvent.RemoveExercise -> viewModelScope.launch {
                removeExerciseFromProgramUseCase(event.programExerciseId)
            }
            is ProgramDetailEvent.Reorder -> reorder(event.from, event.to)
        }
    }

    private fun loadProgram() {
        viewModelScope.launch {
            val program = getProgramByIdUseCase(programId)
            _state.value = _state.value.copy(program = program)
        }
    }

    private fun observeExercises() {
        viewModelScope.launch {
            getProgramExercisesUseCase(programId)
                .catch { _state.value = _state.value.copy(isLoading = false) }
                .collect { exercises ->
                    val details = exercises.associate { pe ->
                        pe.exerciseId to (getExerciseByIdUseCase(pe.exerciseId)
                            ?: return@associate pe.exerciseId to null)
                    }.filterValues { it != null }
                        .mapValues { it.value!! }
                    _state.value = _state.value.copy(
                        exercises       = exercises,
                        exerciseDetails = details,
                        isLoading       = false,
                    )
                }
        }
    }

    private fun startSession() {
        viewModelScope.launch {
            val sessionId = startWorkoutSessionUseCase(programId)
            _effect.send(ProgramDetailEffect.NavigateToSession(sessionId))
        }
    }

    private fun reorder(from: Int, to: Int) {
        val current = _state.value.exercises.toMutableList()
        if (from < 0 || to < 0 || from >= current.size || to >= current.size) return
        val item = current.removeAt(from)
        current.add(to, item)
        _state.value = _state.value.copy(exercises = current)
        viewModelScope.launch {
            reorderProgramExercisesUseCase(programId, current)
        }
    }
}
