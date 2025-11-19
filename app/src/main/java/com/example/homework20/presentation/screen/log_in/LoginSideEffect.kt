package com.example.homework20.presentation.screen.log_in

sealed class LoginSideEffect {
    object NavigateToHome : LoginSideEffect()
    data class ShowSnackbar(val message: String) : LoginSideEffect()
}