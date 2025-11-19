package com.example.homework20.data.repository

import retrofit2.Response
import java.io.IOException

suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): ApiResult<T> {
    return try {
        val response = apiCall()

        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                ApiResult.Success(body)
            } else {
                ApiResult.Error("Empty response body")
            }
        } else {
            ApiResult.Error("Error ${response.code()}: ${response.errorBody()?.string()}")
        }

    } catch (e: IOException) {
        ApiResult.Error("No internet connection")
    } catch (e: Exception) {
        ApiResult.Error("Unexpected error: ${e.localizedMessage}")
    }
}
