package com.example.homework20.presentation.screen.home

import com.example.homework20.data.model.UserDto

data class HomeState(
    val isLoading: Boolean = false,
    val users: List<UserDto> = emptyList(),
    val error: String? = null
)