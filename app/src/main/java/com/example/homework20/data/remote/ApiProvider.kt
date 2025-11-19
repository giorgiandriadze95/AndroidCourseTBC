package com.example.homework20.data.remote

import com.example.homework20.data.service.AuthApi

object ApiProvider {
    val authApi: AuthApi by lazy {
        RetrofitClient.retrofit.create(AuthApi::class.java)
    }
}
