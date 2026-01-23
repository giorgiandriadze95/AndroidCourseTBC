package com.example.finalsummary8.domain.repository

import com.example.finalsummary8.data.model.ChatDto
import retrofit2.Response

interface ChatRepository {
    suspend fun getChatList(): Response<List<ChatDto>>
}