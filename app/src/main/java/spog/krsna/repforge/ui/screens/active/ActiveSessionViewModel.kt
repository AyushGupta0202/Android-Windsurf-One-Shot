package spog.krsna.repforge.ui.screens.active

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import spog.krsna.repforge.domain.usecase.exercise.GetExerciseByIdUseCase
import spog.krsna.repforge.domain.usecase.workout.CompleteSetUseCase
import spog.krsna.repforge.domain.usecase.workout.FinishWorkoutSessionUseCase
import spog.krsna.repforge.domain.usecase.workout.GetProgramExercisesUseCase
import javax.inject.Inject

@HiltViewModel
class ActiveSessionViewModel @Inject constructor(
    private val getProgramExercisesUseCase: GetProgramExercisesUseCase,
    private val getExerciseByIdUseCase: GetExerciseByIdUseCase,
    private val completeSetUseCase: CompleteSetUseCase,
    private val finishWorkoutSessionUseCase: FinishWorkoutSessionUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ActiveSessionState())
    val state: StateFlow<ActiveSessionState> = _state.asStateFlow()

    private val _effect = Channel<ActiveSessionEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    private var sessionId: Long = 0L

    fun onEvent(event: ActiveSessionEvent) {
        when (event) {
            is ActiveSessionEvent.Load -> load(event.sessionId, event.programId)
            is ActiveSessionEvent.CompleteSet -> completeSet(
                event.exerciseId, event.setNumber, event.reps, event.weightKg
            )
            ActiveSessionEvent.NextExercise -> {
                val next = _state.value.currentIndex + 1
                if (next < _state.value.exercises.size) {
                    _state.value = _state.value.copy(currentIndex = next)
                }
            }
            ActiveSessionEvent.PreviousExercise -> {
                val prev = _state.value.currentIndex - 1
                if (prev >= 0) _state.value = _state.value.copy(currentIndex = prev)
            }
            ActiveSessionEvent.FinishSession -> finishSession()
        }
    }

    private fun load(sid: Long, programId: Long) {
        sessionId = sid
        viewModelScope.launch {
            val exercises = getProgramExercisesUseCase.once(programId)
            val details = exercises.associate { pe ->
                pe.exerciseId to (getExerciseByIdUseCase(pe.exerciseId)
                    ?: return@associate pe.exerciseId to null)
            }.filterValues { it != null }.mapValues { it.value!! }
            _state.value = ActiveSessionState(
                exercises       = exercises,
                exerciseDetails = details,
                isLoading       = false,
            )
        }
    }

    private fun completeSet(exerciseId: String, setNumber: Int, reps: Int, weightKg: Float) {
        viewModelScope.launch {
            completeSetUseCase(
                sessionId  = sessionId,
                exerciseId = exerciseId,
                setNumber  = setNumber,
                repsCompleted = reps,
                weightKg   = weightKg,
            )
            val current = _state.value.completedSets[exerciseId] ?: 0
            _state.value = _state.value.copy(
                completedSets = _state.value.completedSets + (exerciseId to current + 1)
            )
        }
    }

    private fun finishSession() {
        viewModelScope.launch {
            finishWorkoutSessionUseCase(sessionId)
            _state.value = _state.value.copy(isFinished = true)
            _effect.send(ActiveSessionEffect.NavigateHome)
        }
    }
}
