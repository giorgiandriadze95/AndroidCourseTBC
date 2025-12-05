package com.example.homework27.presentation.screen.cards

sealed interface CardsSideEffect {
    data class ShowError(val errorMessage: String) : CardsSideEffect
}