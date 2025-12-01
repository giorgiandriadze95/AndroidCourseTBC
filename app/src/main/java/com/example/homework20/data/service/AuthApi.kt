package com.example.homework20.data.service

import com.example.homework20.data.model.LoginRequestDto
import com.example.homework20.data.model.LoginResponseDto
import com.example.homework20.data.model.RegisterRequestDto
import com.example.homework20.data.model.RegisterResponseDto
import com.example.homework20.data.model.UsersResponseDto
import retrofit2.Response
import retrofit2.http.*

interface AuthApi {

    @POST("login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<LoginResponseDto>

    @POST("register")
    suspend fun register(
        @Body request: RegisterRequestDto
    ): Response<RegisterResponseDto>

    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int = 1
    ): Response<UsersResponseDto>

}
