package com.example.homework34.presentation.screens.register

data class RegisterState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)

sealed interface RegisterEvent {
    data class EmailChanged(val email: String) : RegisterEvent
    data class PasswordChanged(val password: String) : RegisterEvent
    data object NextClicked : RegisterEvent
}

sealed interface RegisterSideEffect {
    data object NavigateToSignUp : RegisterSideEffect
}
