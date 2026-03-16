package spog.krsna.repforge.ui.screens.programs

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
import spog.krsna.repforge.domain.usecase.workout.DeleteProgramUseCase
import spog.krsna.repforge.domain.usecase.workout.GetProgramExercisesUseCase
import spog.krsna.repforge.domain.usecase.workout.GetProgramsUseCase
import javax.inject.Inject

@HiltViewModel
class ProgramsListViewModel @Inject constructor(
    private val getProgramsUseCase: GetProgramsUseCase,
    private val deleteProgramUseCase: DeleteProgramUseCase,
    private val getProgramExercisesUseCase: GetProgramExercisesUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProgramsListState())
    val state: StateFlow<ProgramsListState> = _state.asStateFlow()

    private val _effect = Channel<ProgramsListEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    init { onEvent(ProgramsListEvent.Load) }

    fun onEvent(event: ProgramsListEvent) {
        when (event) {
            ProgramsListEvent.Load -> viewModelScope.launch {
                getProgramsUseCase()
                    .catch { _state.value = _state.value.copy(isLoading = false) }
                    .collect { programs ->
                        val counts = programs.associate { p ->
                            p.id to getProgramExercisesUseCase.once(p.id).size
                        }
                        _state.value = ProgramsListState(
                            programs       = programs,
                            exerciseCounts = counts,
                            isLoading      = false,
                        )
                    }
            }
            is ProgramsListEvent.ProgramClick -> viewModelScope.launch {
                _effect.send(ProgramsListEffect.NavigateToDetail(event.programId))
            }
            ProgramsListEvent.CreateNew -> viewModelScope.launch {
                _effect.send(ProgramsListEffect.NavigateToBuilder)
            }
            is ProgramsListEvent.DeleteProgram -> viewModelScope.launch {
                deleteProgramUseCase(event.program)
            }
        }
    }
}
