package com.example.finalsummary8.presentation.screen.chatlist

import androidx.lifecycle.viewModelScope
import com.example.finalsummary8.data.model.ChatDto
import com.example.finalsummary8.domain.usecase.GetChatListUseCase
import com.example.finalsummary8.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatListViewModel @Inject constructor(
    private val getChatListUseCase: GetChatListUseCase
) : BaseViewModel<ChatListState, ChatListEvent, ChatListSideEffect>(ChatListState()) {

    private var originalChatList: List<ChatDto> = emptyList()

    init {
        fetchChatList()
    }

    override fun onEvent(event: ChatListEvent) {
        when (event) {
            is ChatListEvent.SearchChats -> searchChats(event.query)
            ChatListEvent.FilterButtonClicked -> {
                emitSideEffect(ChatListSideEffect.ShowSnackBar("ფილტრის ღილაკზე დაჭერა"))
            }
        }
    }

    private fun fetchChatList() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            try {
                val response = getChatListUseCase()
                if (response.isSuccessful) {
                    val chats = response.body() ?: emptyList()
                    originalChatList = chats
                    updateState { it.copy(isLoading = false, chats = chats) }
                } else {
                    updateState { it.copy(isLoading = false, errorMessage = "Error fetching data: ${response.code()}") }
                }
            } catch (e: Exception) {
                updateState { it.copy(isLoading = false, errorMessage = "Network error: ${e.message}") }
            }
        }
    }

    private fun searchChats(query: String) {
        viewModelScope.launch {
            val filteredList = getChatListUseCase.searchChats(originalChatList, query)
            updateState { it.copy(chats = filteredList) }
        }
    }
}