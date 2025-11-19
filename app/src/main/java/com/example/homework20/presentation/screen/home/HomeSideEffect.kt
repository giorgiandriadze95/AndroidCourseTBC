package com.example.homework20.presentation.screen.home

sealed class HomeSideEffect {
    data class ShowSnackbar(val message: String) : HomeSideEffect()
}