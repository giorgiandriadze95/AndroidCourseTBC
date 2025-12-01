package com.example.homework20.data.repository

import com.example.homework20.data.model.LoginRequestDto
import com.example.homework20.data.model.LoginResponseDto
import com.example.homework20.data.model.RegisterRequestDto
import com.example.homework20.data.model.RegisterResponseDto
import com.example.homework20.data.model.UsersResponseDto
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