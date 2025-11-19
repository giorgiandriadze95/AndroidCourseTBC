package com.example.homework20.data.service

import com.example.homework20.data.dto.*
import retrofit2.Response
import retrofit2.http.*

interface AuthApi {

    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @POST("register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<RegisterResponse>

    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int = 1
    ): Response<UsersResponse>
}
