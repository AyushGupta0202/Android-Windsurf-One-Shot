package spog.krsna.repforge.ui.screens.splash

data class SplashState(val isReady: Boolean = false)

sealed interface SplashEvent {
    data object Load : SplashEvent
}

sealed interface SplashEffect {
    data object NavigateToHome : SplashEffect
}
