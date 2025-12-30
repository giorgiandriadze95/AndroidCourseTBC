package com.example.homework28.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.homework28.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor() :
    BaseViewModel<
            SplashContract.State,
            SplashContract.Event,
            SplashContract.SideEffect
            >(SplashContract.State()) {

    override fun onEvent(event: SplashContract.Event) {
        when (event) {
            SplashContract.Event.OnStart -> startSplash()
        }
    }

    private fun startSplash() {
        viewModelScope.launch {
            delay(3000)
            emitSideEffect(SplashContract.SideEffect.NavigateToCategory)
        }
    }
}
