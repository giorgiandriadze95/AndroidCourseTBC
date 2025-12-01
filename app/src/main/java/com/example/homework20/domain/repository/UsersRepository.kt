package com.example.homework20.domain.repository

import androidx.room.compiler.processing.util.Resource
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(page: Int): Flow<Resource<List<UserEntity>>>
}