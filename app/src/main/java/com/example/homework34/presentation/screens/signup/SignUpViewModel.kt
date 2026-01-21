package com.example.homework34.presentation.screens.signup

import com.example.homework34.presentation.common.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor() : BaseViewModel<SignUpState, SignUpEvent, SignUpSideEffect>(initialState = SignUpState()) {

    override fun onEvent(event: SignUpEvent) {
        when (event) {
            is SignUpEvent.UsernameChanged -> updateState { it.copy(username = event.username) }
            SignUpEvent.SignUpClicked -> {
                // Handle sign up logic here
            }
        }
    }
}