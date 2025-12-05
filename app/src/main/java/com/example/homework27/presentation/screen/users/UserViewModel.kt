package com.example.homework27.presentation.screen.users

import androidx.lifecycle.viewModelScope
import com.example.homework27.domain.repository.UserRepository
import com.example.homework27.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : BaseViewModel<UserState, UserEvents, UserSideEffect>(UserState()) {

    init {
        viewModelScope.launch {
            userRepository.getUsers().collectLatest { users ->
                updateState { it.copy(users = users) }
            }
        }
    }

    override fun onEvent(event: UserEvents) {
        when (event) {
            is UserEvents.RefreshUsers -> refreshUsers()
            is UserEvents.NetworkStatusChanged -> updateState { it.copy(isOnline = event.isOnline) }
        }
    }

    private fun refreshUsers() {
        if (!state.value.isOnline) {
            return
        }

        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }

            try {
                userRepository.fetchAndSaveUsers(isOnline = state.value.isOnline)
            } catch (e: Exception) {
                emitSideEffect(UserSideEffect.ShowError(e.message ?: "Unknown error occurred"))
            } finally {
                updateState { it.copy(isLoading = false) }
            }
        }
    }
}