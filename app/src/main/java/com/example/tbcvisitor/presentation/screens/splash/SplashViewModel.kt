package com.example.tbcvisitor.presentation.screens.splash

import androidx.lifecycle.viewModelScope
import com.example.tbcvisitor.presentation.common.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor() :
    BaseViewModel<SplashState, SplashEvent, SplashSideEffect>(initialState = SplashState()) {
    init {
        onEvent(SplashEvent.ScreenInitialized)
    }

    override fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.ScreenInitialized -> {
                startLoadingAndNavigate()
            }
        }
    }

    private fun startLoadingAndNavigate() {
        viewModelScope.launch {
            delay(3000)
            emitSideEffect(SplashSideEffect.NavigateToLogin)
            updateState { it.copy(isLoading = false) }
        }
    }
}