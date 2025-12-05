package com.example.homework27.data.common

import retrofit2.Response

class HandleResponse {
    fun <T : Any> handle(response: Response<T>): Resource<T> {
        return if (response.isSuccessful) {
            response.body()?.let {
                Resource.Success(it)
            } ?: Resource.Error("Error: Empty response body")
        } else {
            Resource.Error("Error: ${response.code()}")
        }
    }
}

sealed class Resource<T> {
    data class Success<T>(val data: T) : Resource<T>()
    data class Error<T>(val errorMessage: String) : Resource<T>()
    class Loading<T> : Resource<T>()
}