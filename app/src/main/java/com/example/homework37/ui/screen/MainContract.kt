package com.example.homework37.ui.screen

object MainContract {
    data class State(
        val email: String = "",
        val password: String = "",
        val loginStatus: String = ""
    )

    sealed interface Event {
        data class OnEmailChanged(val text: String) : Event
        data class OnPasswordChanged(val text: String) : Event
        object OnLoginClicked : Event
    }

    sealed interface SideEffect {

    }
}