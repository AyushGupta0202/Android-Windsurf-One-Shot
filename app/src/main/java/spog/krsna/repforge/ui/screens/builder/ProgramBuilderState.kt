package spog.krsna.repforge.ui.screens.builder

data class ProgramBuilderState(
    val name: String = "",
    val description: String = "",
    val isLoading: Boolean = false,
    val nameError: String? = null,
)

sealed interface ProgramBuilderEvent {
    data class NameChanged(val value: String) : ProgramBuilderEvent
    data class DescriptionChanged(val value: String) : ProgramBuilderEvent
    data object Save : ProgramBuilderEvent
}

sealed interface ProgramBuilderEffect {
    data class NavigateToProgramDetail(val programId: Long) : ProgramBuilderEffect
    data object NavigateBack : ProgramBuilderEffect
}
