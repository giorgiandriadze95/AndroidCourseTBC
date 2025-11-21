package com.example.homework20.presentation.screen.chatlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.data.model.ChatDto
import com.example.homework20.domain.usecase.GetChatListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatListViewModel @Inject constructor(
    private val getChatListUseCase: GetChatListUseCase
) : ViewModel() {

    private val _chatListState = MutableStateFlow<ChatListState>(ChatListState.Loading)
    val chatListState: StateFlow<ChatListState> = _chatListState.asStateFlow()

    private var originalChatList: List<ChatDto> = emptyList()

    init {
        fetchChatList()
    }

    private fun fetchChatList() {
        viewModelScope.launch {
            try {
                val response = getChatListUseCase.getChatList()
                if (response.isSuccessful) {
                    val chats = response.body() ?: emptyList()
                    originalChatList = chats
                    _chatListState.value = ChatListState.Success(chats)
                } else {
                    _chatListState.value = ChatListState.Error("Error fetching data: ${response.code()}")
                }
            } catch (e: Exception) {
                _chatListState.value = ChatListState.Error("Network error: ${e.message}")
            }
        }
    }

    fun searchChats(query: String) {
        viewModelScope.launch {
            val filteredList = getChatListUseCase.searchChats(originalChatList, query)
            _chatListState.value = ChatListState.Success(filteredList)
        }
    }
}

sealed class ChatListState {
    data object Loading : ChatListState()
    data class Success(val chats: List<ChatDto>) : ChatListState()
    data class Error(val message: String) : ChatListState()
}