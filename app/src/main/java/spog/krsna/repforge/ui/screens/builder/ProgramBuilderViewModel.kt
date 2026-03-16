package spog.krsna.repforge.ui.screens.builder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import spog.krsna.repforge.domain.usecase.workout.CreateProgramUseCase
import javax.inject.Inject

@HiltViewModel
class ProgramBuilderViewModel @Inject constructor(
    private val createProgramUseCase: CreateProgramUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProgramBuilderState())
    val state: StateFlow<ProgramBuilderState> = _state.asStateFlow()

    private val _effect = Channel<ProgramBuilderEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: ProgramBuilderEvent) {
        when (event) {
            is ProgramBuilderEvent.NameChanged ->
                _state.value = _state.value.copy(name = event.value, nameError = null)
            is ProgramBuilderEvent.DescriptionChanged ->
                _state.value = _state.value.copy(description = event.value)
            ProgramBuilderEvent.Save -> save()
        }
    }

    private fun save() {
        val name = _state.value.name.trim()
        if (name.isBlank()) {
            _state.value = _state.value.copy(nameError = "Program name is required")
            return
        }
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            val id = createProgramUseCase(name, _state.value.description.trim())
            _state.value = _state.value.copy(isLoading = false)
            _effect.send(ProgramBuilderEffect.NavigateToProgramDetail(id))
        }
    }
}
