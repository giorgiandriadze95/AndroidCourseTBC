package com.example.homework18.presentation.screen.sign_up

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.homework18.App
import com.example.homework18.data.AuthRequest
import com.example.homework18.data.network.NetworkModule
import com.example.homework18.data.repository.AuthRepository
import com.example.homework18.presentation.extension.isEmailValid
import com.example.homework18.presentation.extension.isFieldEmpty
import kotlinx.coroutines.launch

class RegisterViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AuthRepository

    init {
        val app = application as App
        repository = AuthRepository(NetworkModule.authApi, app.preferencesDataStore)
    }

    private val _registerStatus = MutableLiveData<Result<String>>()
    val registerStatus: LiveData<Result<String>> = _registerStatus

    private val _validationError = MutableLiveData<String>()
    val validationError: LiveData<String> = _validationError

    fun register(email: String, password: String) {
        if (email.isFieldEmpty() || password.isFieldEmpty()) {
            _validationError.value = "Email and password fields cannot be empty."
            return
        }

        if (!email.isEmailValid()) {
            _validationError.value = "Please enter a valid email address."
            return
        }

        if (email != "eve.holt@reqres.in") {
            _validationError.value = "Registration is only allowed for: eve.holt@reqres.in"
            return
        }

        viewModelScope.launch {
            val request = AuthRequest(email, password)
            val result = repository.registerUser(request)
            _registerStatus.value = result
        }
    }
}