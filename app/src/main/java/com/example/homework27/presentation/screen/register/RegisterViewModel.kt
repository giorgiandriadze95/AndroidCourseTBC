package com.example.homework27.presentation.screen.register

import androidx.lifecycle.viewModelScope
import com.example.homework27.presentation.common.BaseViewModel
import kotlinx.coroutines.launch

class RegisterViewModel : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(
    initialState = RegisterState()
) {
    init {
        onEvent(RegisterEvent.LoadSubjects)
    }

    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.LoadSubjects -> loadSubjects()
        }
    }

    private fun loadSubjects() {
        updateState { it.copy(isLoading = true) }

        viewModelScope.launch {
            updateState {
                it.copy(
                    isLoading = false,
                )
            }
        }
    }
}