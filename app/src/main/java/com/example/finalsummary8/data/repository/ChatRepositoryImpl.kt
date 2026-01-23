package com.example.finalsummary8.data.repository

import com.example.finalsummary8.data.model.ChatDto
import com.example.finalsummary8.data.remote.service.ChatApiService
import com.example.finalsummary8.domain.repository.ChatRepository
import retrofit2.Response
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val chatApiService: ChatApiService
) : ChatRepository {

    override suspend fun getChatList(): Response<List<ChatDto>> {
        return chatApiService.getChatList()
    }
}