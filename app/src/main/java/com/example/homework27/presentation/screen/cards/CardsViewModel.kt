package com.example.homework27.presentation.screen.cards

import androidx.lifecycle.viewModelScope
import com.example.homework27.data.model.WorkspaceDto
import com.example.homework27.domain.usecase.GetWorkspacesUseCase
import com.example.homework27.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CardsViewModel @Inject constructor(
    private val getWorkspacesUseCase: GetWorkspacesUseCase
) : BaseViewModel<CardsState, CardsEvent, CardsSideEffect>(CardsState()) {

    init {
        onEvent(CardsEvent.LoadWorkspaces)
    }

    override fun onEvent(event: CardsEvent) {
        when (event) {
            CardsEvent.LoadWorkspaces -> getWorkspaces()
        }
    }

    private fun getWorkspaces() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            try {
                val workspaces = getWorkspacesUseCase.invoke()
                updateState { it.copy(workspaces = workspaces, isLoading = false) }

            } catch (e: Exception) {
                updateState { it.copy(isLoading = false) }
                emitSideEffect(CardsSideEffect.ShowError(e.message ?: "Unknown error"))
            }
        }
    }
}

data class CardsState(
    val workspaces: List<WorkspaceDto> = emptyList(),
    val isLoading: Boolean = false
)

sealed interface CardsEvent {
    data object LoadWorkspaces : CardsEvent
}

sealed interface CardsSideEffect {
    data class ShowError(val errorMessage: String) : CardsSideEffect
}