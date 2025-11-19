package com.example.homework20.presentation.screen.sign_up

sealed class RegisterEvent {
    data class EmailChanged(val value: String) : RegisterEvent()
    data class PasswordChanged(val value: String) : RegisterEvent()
    object Submit : RegisterEvent()
}
