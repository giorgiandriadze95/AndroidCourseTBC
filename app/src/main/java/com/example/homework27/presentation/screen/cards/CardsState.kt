package com.example.homework27.presentation.screen.cards

import com.example.homework27.data.model.WorkspaceDto

data class CardsState(
    val workspaces: List<WorkspaceDto> = emptyList(),
    val isLoading: Boolean = false
)
