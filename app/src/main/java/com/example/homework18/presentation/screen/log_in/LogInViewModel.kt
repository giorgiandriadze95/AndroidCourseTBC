package com.example.homework18.presentation.screen.log_in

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

class LogInViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: AuthRepository

    init {
        val app = application as App
        repository = AuthRepository(NetworkModule.authApi, app.preferencesDataStore)
    }

    private val _loginStatus = MutableLiveData<Result<String>>()
    val loginStatus: LiveData<Result<String>> = _loginStatus

    private val _validationError = MutableLiveData<String>()
    val validationError: LiveData<String> = _validationError

    fun logIn(email: String, password: String) {
        if (email.isFieldEmpty() || password.isFieldEmpty()) {
            _validationError.value = "Email and password fields cannot be empty."
            return
        }

        if (!email.isEmailValid()) {
            _validationError.value = "Please enter a valid email address."
            return
        }

        viewModelScope.launch {
            val request = AuthRequest(email, password)
            val result = repository.loginUser(request)
            _loginStatus.value = result
        }
    }
}