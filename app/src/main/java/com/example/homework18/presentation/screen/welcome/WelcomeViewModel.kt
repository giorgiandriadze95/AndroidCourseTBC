package com.example.homework18.presentation.screen.welcome

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework18.App
import com.example.homework18.data.network.NetworkModule
import com.example.homework18.data.repository.AuthRepository
import kotlinx.coroutines.launch

class WelcomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AuthRepository

    init {
        val app = application as App
        repository = AuthRepository(NetworkModule.authApi, app.preferencesDataStore)
    }

    fun logOut() {
        viewModelScope.launch {
            repository.clearToken()
        }
    }
}