package com.example.homework34.presentation.screens.login

import com.example.homework34.presentation.common.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : BaseViewModel<LoginState, LoginEvent, LoginSideEffect>(initialState = LoginState()) {

    override fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> updateState { it.copy(email = event.email) }
            is LoginEvent.PasswordChanged -> updateState { it.copy(password = event.password) }
            LoginEvent.LoginClicked -> {
                // Handle login logic here
            }
        }
    }
}