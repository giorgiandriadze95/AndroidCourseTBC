package com.example.homework20.presentation.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.homework20.data.local.AppDataStore

class ProfileViewModelFactory(
    private val dataStore: AppDataStore
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ProfileViewModel(dataStore) as T
    }
}