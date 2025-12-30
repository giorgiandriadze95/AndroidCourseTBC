package com.example.homework28.presentation.screen.splash

object SplashContract {

    data class State(
        val isLoading: Boolean = true
    )

    sealed interface Event {
        object OnStart : Event
    }

    sealed interface SideEffect {
        object NavigateToCategory : SideEffect
    }
}