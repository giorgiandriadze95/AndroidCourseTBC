package com.example.homework27.presentation.screen.users

sealed interface UserSideEffect {
    data class ShowError(val message: String) : UserSideEffect
}