package com.example.homework20.presentation.screen.log_in

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.homework20.data.local.AppDataStore
import com.example.homework20.data.repository.AuthRepository

class LoginViewModelFactory(
    private val repository: AuthRepository,
    private val dataStore: AppDataStore
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(repository, dataStore) as T
    }
}
