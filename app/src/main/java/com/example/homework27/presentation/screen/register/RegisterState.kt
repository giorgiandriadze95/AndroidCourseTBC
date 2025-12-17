package com.example.homework27.presentation.screen.register

data class RegisterState(
    val subjects: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)