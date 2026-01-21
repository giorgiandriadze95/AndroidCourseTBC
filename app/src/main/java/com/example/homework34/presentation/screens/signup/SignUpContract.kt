package com.example.homework34.presentation.screens.signup

data class SignUpState(
    val username: String = "",
    val isLoading: Boolean = false
)

sealed interface SignUpEvent {
    data class UsernameChanged(val username: String) : SignUpEvent
    data object SignUpClicked : SignUpEvent
}

sealed interface SignUpSideEffect {
    // Define side effects if any, e.g., navigate to home screen after sign up
}
