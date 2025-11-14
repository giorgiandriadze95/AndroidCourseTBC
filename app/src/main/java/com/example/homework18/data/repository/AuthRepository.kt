package com.example.homework18.data.repository

import com.example.homework18.data.AuthRequest
import com.example.homework18.data.AuthResponse
import com.example.homework18.data.local.PreferencesDataStore
import com.example.homework18.data.network.AuthApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import retrofit2.Response
import java.io.IOException

class AuthRepository(
    private val authApi: AuthApi,
    private val dataStore: PreferencesDataStore
) {

    suspend fun loginUser(request: AuthRequest): Result<String> = withContext(Dispatchers.IO) {
        handleApiCall(authApi.login(request))
    }

    suspend fun registerUser(request: AuthRequest): Result<String> = withContext(Dispatchers.IO) {
        handleApiCall(authApi.register(request))
    }

    fun readToken() = dataStore.readToken
    suspend fun clearToken() = dataStore.clearToken()

    private suspend fun <T> handleApiCall(response: Response<T>): Result<String> {
        if (response.isSuccessful) {
            val authResponse = response.body()
            val token = if (authResponse is AuthResponse) {
                authResponse.token
            } else {
                null
            }

            return if (token != null) {
                dataStore.saveToken(token)
                Result.success(token)
            } else {
                Result.failure(IOException("Authentication successful but token is missing"))
            }
        } else {
            val errorBody = response.errorBody()?.string()
            val errorMessage = extractErrorMessage(errorBody)
            return Result.failure(IOException(errorMessage))
        }
    }

    private fun extractErrorMessage(errorBody: String?): String {
        return try {
            errorBody?.let {
                val jsonObject = JSONObject(it)
                jsonObject.getString("error")
            } ?: "Unknown server error"
        } catch (e: Exception) {
            "Failed to parse error message"
        }
    }
}