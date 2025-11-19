package com.example.homework20.presentation.screen.sign_up

sealed class RegisterSideEffect {
    object NavigateBackToLogin : RegisterSideEffect()
    data class ShowSnackbar(val message: String) : RegisterSideEffect()
}