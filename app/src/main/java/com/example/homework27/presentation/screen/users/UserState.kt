package com.example.homework27.presentation.screen.users

import com.example.homework27.domain.model.User

data class UserState(
    val users: List<User> = emptyList(),
    val isLoading: Boolean = false,
    val isOnline: Boolean = false,
    val errorMessage: String? = null
)