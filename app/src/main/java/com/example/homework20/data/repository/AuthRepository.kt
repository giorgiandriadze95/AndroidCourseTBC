package com.example.homework20.data.repository

import com.example.homework20.data.dto.*

interface AuthRepository {
    suspend fun login(request: LoginRequestDto): ApiResult<LoginResponseDto>
    suspend fun register(request: RegisterRequestDto): ApiResult<RegisterResponseDto>
    suspend fun getUsers(page: Int = 1): ApiResult<UsersResponseDto>
}

