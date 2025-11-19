package com.example.homework20.presentation.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.data.local.AppDataStore
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val dataStore: AppDataStore
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<ProfileSideEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: ProfileEvent) {
        when (event) {
            ProfileEvent.LogoutClicked -> logout()
        }
    }

    private fun logout() {
        viewModelScope.launch {
            _state.value = ProfileState(isLoading = true)

            dataStore.clearToken()

            _state.value = ProfileState(isLoading = false)

            _effect.emit(ProfileSideEffect.NavigateToLogin)
        }
    }
}