package com.example.finalsummary8.presentation.screen.chatlist

import com.example.finalsummary8.data.model.ChatDto

data class ChatListState(
    val isLoading: Boolean = false,
    val chats: List<ChatDto> = emptyList(),
    val errorMessage: String? = null
)

sealed class ChatListEvent {
    data class SearchChats(val query: String) : ChatListEvent()
    data object FilterButtonClicked : ChatListEvent()
}

sealed class ChatListSideEffect {
    data class ShowSnackBar(val message: String) : ChatListSideEffect()
}
