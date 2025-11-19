package com.example.homework20.data.repository

import com.example.homework20.data.dto.*
import com.example.homework20.data.remote.ApiProvider

class AuthRepositoryImpl : AuthRepository {
    private val api = ApiProvider.authApi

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