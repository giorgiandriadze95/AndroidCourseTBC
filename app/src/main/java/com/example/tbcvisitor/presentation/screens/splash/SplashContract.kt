package com.example.tbcvisitor.presentation.screens.splash

data class SplashState (
    val isLoading: Boolean = true
)

sealed interface SplashEvent {
    data object ScreenInitialized : SplashEvent
}

sealed interface SplashSideEffect {
    data object NavigateToLogin : SplashSideEffect
}