package com.example.homework20.presentation.screen.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.data.local.AppDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val dataStore: AppDataStore
) : ViewModel() {

    private val _state = MutableStateFlow(SplashState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<SplashSideEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.CheckToken -> checkToken()
        }
    }

    private fun checkToken() {
        viewModelScope.launch {
            val token = dataStore.getToken()

            if (token.isNullOrEmpty()) {
                _effect.emit(SplashSideEffect.NavigateToLogin)
            } else {
                _effect.emit(SplashSideEffect.NavigateToHome)
            }
        }
    }
}