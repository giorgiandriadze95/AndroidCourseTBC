package com.example.homework18.presentation.screen.splash

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.homework18.App
import com.example.homework18.data.network.NetworkModule
import com.example.homework18.data.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SplashViewModel(application: Application) : AndroidViewModel(application) {

    private val _isUserAuthenticated = MutableLiveData<Boolean>()
    val isUserAuthenticated: LiveData<Boolean> = _isUserAuthenticated

    private val repository: AuthRepository

    init {
        val app = application as App
        repository = AuthRepository(NetworkModule.authApi, app.preferencesDataStore)
        checkAuthenticationStatus()
    }

    private fun checkAuthenticationStatus() {
        viewModelScope.launch {
            delay(1000)

            val token = repository.readToken().first()

            _isUserAuthenticated.value = !token.isNullOrEmpty()
        }
    }
}