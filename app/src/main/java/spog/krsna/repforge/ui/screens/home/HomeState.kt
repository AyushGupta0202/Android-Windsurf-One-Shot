package spog.krsna.repforge.ui.screens.home

data class HomeState(
    val programCount: Int = 0,
    val isLoading: Boolean = true,
)

sealed interface HomeEvent {
    data object Load : HomeEvent
    data object NavigateToPrograms : HomeEvent
    data object NavigateToBrowser : HomeEvent
}

sealed interface HomeEffect {
    data object GoToPrograms : HomeEffect
    data object GoToBrowser : HomeEffect
}
