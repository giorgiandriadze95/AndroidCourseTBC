package com.example.homework20.presentation.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.data.repository.ApiResult
import com.example.homework20.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<HomeSideEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.LoadUsers -> loadUsers()
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            when (val response = repository.getUsers(page = 1)) {

                is ApiResult.Success -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        users = response.data.data
                    )
                }

                is ApiResult.Error -> {
                    _state.value = _state.value.copy(isLoading = false)
                    _effect.emit(HomeSideEffect.ShowSnackbar(response.message))
                }
            }
        }
    }
}