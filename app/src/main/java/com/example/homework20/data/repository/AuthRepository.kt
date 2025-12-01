package com.example.homework20.data.repository

import com.example.homework20.data.model.LoginRequestDto
import com.example.homework20.data.model.LoginResponseDto
import com.example.homework20.data.model.RegisterRequestDto
import com.example.homework20.data.model.RegisterResponseDto
import com.example.homework20.data.model.UsersResponseDto

interface AuthRepository {
    suspend fun login(request: LoginRequestDto): ApiResult<LoginResponseDto>
    suspend fun register(request: RegisterRequestDto): ApiResult<RegisterResponseDto>
    suspend fun getUsers(page: Int): ApiResult<UsersResponseDto>
}

