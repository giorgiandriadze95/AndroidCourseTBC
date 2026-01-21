package com.example.homework34.presentation.screens.login

data class LoginState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)

sealed interface LoginEvent {
    data class EmailChanged(val email: String) : LoginEvent
    data class PasswordChanged(val password: String) : LoginEvent
    data object LoginClicked : LoginEvent
}

sealed interface LoginSideEffect {
    // Define side effects if any, e.g., navigation to home screen
}
