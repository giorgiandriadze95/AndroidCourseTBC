package com.example.homework20.presentation.screen.sign_up

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.data.model.RegisterRequestDto
import com.example.homework20.data.repository.ApiResult
import com.example.homework20.data.repository.AuthRepository
import com.example.homework20.presentation.extension.isFieldEmpty
import com.example.homework20.presentation.extension.isEmailValid
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<RegisterSideEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.EmailChanged ->
                _state.value = _state.value.copy(
                    email = event.value,
                    emailError = null
                )

            is RegisterEvent.PasswordChanged ->
                _state.value = _state.value.copy(
                    password = event.value,
                    passwordError = null
                )

            RegisterEvent.Submit -> register()
        }
    }

    private fun register() {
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

            val response = repository.register(
                RegisterRequestDto(
                    email = current.email,
                    password = current.password
                )
            )

            _state.value = _state.value.copy(isLoading = false)

            when (response) {
                is ApiResult.Success -> {

                    _effect.emit(RegisterSideEffect.NavigateBackToLogin)
                }

                is ApiResult.Error -> {
                    _effect.emit(RegisterSideEffect.ShowSnackbar(response.message))
                }
            }
        }
    }
}