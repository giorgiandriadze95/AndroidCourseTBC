package com.example.homework27.presentation.screen.cards

sealed interface CardsEvent {
    data object LoadWorkspaces : CardsEvent
}