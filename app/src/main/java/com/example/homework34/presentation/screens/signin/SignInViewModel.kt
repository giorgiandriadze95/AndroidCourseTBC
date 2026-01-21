package com.example.homework34.presentation.screens.signin

import com.example.homework34.presentation.common.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor() : BaseViewModel<SignInState, SignInEvent, SignInSideEffect>(initialState = SignInState()) {

    override fun onEvent(event: SignInEvent) {
        when (event) {
            SignInEvent.LoginClicked -> emitSideEffect(SignInSideEffect.NavigateToLogin)
            SignInEvent.RegisterClicked -> emitSideEffect(SignInSideEffect.NavigateToRegister)
        }
    }
}