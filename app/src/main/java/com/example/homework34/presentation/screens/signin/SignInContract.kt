package com.example.homework34.presentation.screens.signin

// State is empty as there's no state to manage on this screen
data class SignInState(
    val isLoading: Boolean = false
)

sealed interface SignInEvent {
    data object LoginClicked : SignInEvent
    data object RegisterClicked : SignInEvent
}

sealed interface SignInSideEffect {
    data object NavigateToLogin : SignInSideEffect
    data object NavigateToRegister : SignInSideEffect
}
