package com.example.homework27.domain.repository

import com.example.homework27.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<List<User>>
    suspend fun fetchAndSaveUsers(isOnline: Boolean)
}