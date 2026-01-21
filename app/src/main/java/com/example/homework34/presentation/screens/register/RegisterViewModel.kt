package com.example.homework34.presentation.screens.register

import com.example.homework34.presentation.common.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor() : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(initialState = RegisterState()) {

    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.EmailChanged -> updateState { it.copy(email = event.email) }
            is RegisterEvent.PasswordChanged -> updateState { it.copy(password = event.password) }
            RegisterEvent.NextClicked -> emitSideEffect(RegisterSideEffect.NavigateToSignUp)
        }
    }
}