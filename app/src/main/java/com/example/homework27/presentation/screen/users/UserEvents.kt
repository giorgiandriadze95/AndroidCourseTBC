package com.example.homework27.presentation.screen.users

sealed class UserEvents {
    data object RefreshUsers : UserEvents()
    data class NetworkStatusChanged(val isOnline: Boolean) : UserEvents()
}