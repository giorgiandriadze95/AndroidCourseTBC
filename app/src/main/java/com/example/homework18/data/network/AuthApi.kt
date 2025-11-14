package com.example.homework18.data.network

import com.example.homework18.data.AuthRequest
import com.example.homework18.data.AuthResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("login")
    suspend fun login(@Body request: AuthRequest): Response<AuthResponse>

    @POST("register")
    suspend fun register(@Body request: AuthRequest): Response<AuthResponse>
}
