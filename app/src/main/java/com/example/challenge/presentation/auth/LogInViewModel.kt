package com.example.challenge.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.challenge.data.common.Resource
import com.example.challenge.domain.usecase.datastore.SaveTokenUseCase
import com.example.challenge.domain.usecase.LogInUseCase // Corrected import
import com.example.challenge.presentation.event.log_in.LogInEvent
import com.example.challenge.presentation.state.log_in.LogInState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LogInViewModel @Inject constructor(
    private val logInUseCase: LogInUseCase,
    private val saveTokenUseCase: SaveTokenUseCase
) : ViewModel() {
    private val _logInState = MutableStateFlow(LogInState())
    val logInState = _logInState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<LogInUiEvent>()
    val uiEvent: MutableSharedFlow<LogInUiEvent> get() = _uiEvent

    fun onEvent(event: LogInEvent) {
        when (event) {
            is LogInEvent.LogIn -> logIn(event.email, event.password)
            is LogInEvent.ResetErrorMessage -> updateErrorMessage(null)
        }
    }

    private fun logIn(email: String, password: String) {
        viewModelScope.launch {
            logInUseCase(email, password).collect {
                when(it) {
                    is Resource.Loading -> _logInState.update { currentState ->
                        currentState.copy(isLoading = it.loading)
                    }
                    is Resource.Success -> {
                        _logInState.update { currentState -> currentState.copy(accessToken = it.data.accessToken) }
                        saveTokenUseCase(it.data.accessToken)
                        _uiEvent.emit(LogInUiEvent.NavigateToConnections)
                    }
                    is Resource.Error -> updateErrorMessage(message = it.errorMessage)
                }
            }
        }
    }

    private fun updateErrorMessage(message: String?) {
        _logInState.update { currentState -> currentState.copy(errorMessage = message, isLoading = false) }
    }

    sealed interface LogInUiEvent {
        object NavigateToConnections : LogInUiEvent
    }
}