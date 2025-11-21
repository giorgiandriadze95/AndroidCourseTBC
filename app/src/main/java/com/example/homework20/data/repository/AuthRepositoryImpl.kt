package com.example.homework20.data.repository

import com.example.homework20.data.dto.LoginRequestDto
import com.example.homework20.data.dto.LoginResponseDto
import com.example.homework20.data.dto.RegisterRequestDto
import com.example.homework20.data.dto.RegisterResponseDto
import com.example.homework20.data.dto.UsersResponseDto
import com.example.homework20.data.service.AuthApi

class AuthRepositoryImpl(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun login(request: LoginRequestDto): ApiResult<LoginResponseDto> {
        return safeApiCall { api.login(request) }
    }

    override suspend fun register(request: RegisterRequestDto): ApiResult<RegisterResponseDto> {
        return safeApiCall { api.register(request) }
    }

    override suspend fun getUsers(page: Int): ApiResult<UsersResponseDto> {
        return safeApiCall { api.getUsers(page) }
    }
}