package spog.krsna.repforge.ui.screens.home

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
import spog.krsna.repforge.domain.usecase.workout.GetProgramsUseCase
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getProgramsUseCase: GetProgramsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    private val _effect = Channel<HomeEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    init {
        onEvent(HomeEvent.Load)
    }

    fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.Load -> viewModelScope.launch {
                getProgramsUseCase()
                    .catch { _state.value = _state.value.copy(isLoading = false) }
                    .collect { programs ->
                        _state.value = HomeState(
                            programCount = programs.size,
                            isLoading    = false,
                        )
                    }
            }
            HomeEvent.NavigateToPrograms -> viewModelScope.launch {
                _effect.send(HomeEffect.GoToPrograms)
            }
            HomeEvent.NavigateToBrowser -> viewModelScope.launch {
                _effect.send(HomeEffect.GoToBrowser)
            }
        }
    }
}
