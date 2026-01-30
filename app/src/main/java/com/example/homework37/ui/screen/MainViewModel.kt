package com.example.homework37.ui.screen

import com.example.homework37.ui.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() :
    BaseViewModel<MainContract.State, MainContract.Event, MainContract.SideEffect>(
        initialState = MainContract.State()
    ) {
    override fun onEvent(event: MainContract.Event) {
        when (event) {
            is MainContract.Event.OnEmailChanged -> {
                updateState { it.copy(email = event.text) }
            }

            is MainContract.Event.OnPasswordChanged -> {
                updateState { it.copy(password = event.text) }
            }

            is MainContract.Event.OnLoginClicked -> {
                val currentState = state.value
                if (currentState.email == "admin" && currentState.password == "123")
                    updateState { it.copy(loginStatus = "წარმატებული შესვლა!") }
                else {
                    updateState { it.copy(loginStatus = "მონაცემები არასწორია") }
                }
            }
        }
    }
}