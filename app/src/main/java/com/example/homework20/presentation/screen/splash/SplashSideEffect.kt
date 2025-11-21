package com.example.homework20.presentation.screen.splash

sealed class SplashSideEffect {
    object NavigateToHome : SplashSideEffect()
    object NavigateToLogin : SplashSideEffect()
}