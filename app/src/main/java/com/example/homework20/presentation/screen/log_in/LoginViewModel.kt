package com.example.homework20.presentation.screen.log_in

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.data.model.LoginRequestDto
import com.example.homework20.data.repository.ApiResult
import com.example.homework20.data.repository.AuthRepository
import com.example.homework20.presentation.extension.isEmailValid
import com.example.homework20.presentation.extension.isFieldEmpty
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: AuthRepository,
    private val dataStore: com.example.homework20.data.local.AppDataStore
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<LoginSideEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged ->
                _state.value = _state.value.copy(
                    email = event.value,
                    emailError = null
                )

            is LoginEvent.PasswordChanged ->
                _state.value = _state.value.copy(
                    password = event.value,
                    passwordError = null
                )

            LoginEvent.Submit -> login()
        }
    }

    private fun login() {
        val current = _state.value

        if (current.email.isFieldEmpty()) {
            _state.value = current.copy(emailError = "Email field is empty")
            return
        }

        if (!current.email.isEmailValid()) {
            _state.value = current.copy(emailError = "Incorrect email format")
            return
        }

        if (current.password.isFieldEmpty()) {
            _state.value = current.copy(passwordError = "Password field is empty")
            return
        }

        if (current.password.length < 3) {
            _state.value = current.copy(passwordError = "Password is too short")
            return
        }

        viewModelScope.launch {

            _state.value = current.copy(isLoading = true)

            val response = repository.login(
                LoginRequestDto(
                    email = current.email,
                    password = current.password
                )
            )

            _state.value = _state.value.copy(isLoading = false)

            when (response) {
                is ApiResult.Success -> {
                    // Save token
                    dataStore.saveToken(response.data.token)

                    // Navigate to home
                    _effect.emit(LoginSideEffect.NavigateToHome)
                }

                is ApiResult.Error -> {
                    _effect.emit(LoginSideEffect.ShowSnackbar(response.message))
                }
            }
        }
    }
}
