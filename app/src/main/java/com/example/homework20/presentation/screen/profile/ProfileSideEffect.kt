package com.example.homework20.presentation.screen.profile

sealed class ProfileSideEffect {
    object NavigateToLogin : ProfileSideEffect()
    data class ShowSnackbar(val message: String) : ProfileSideEffect()
}