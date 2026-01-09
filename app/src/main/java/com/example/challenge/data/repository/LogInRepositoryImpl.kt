package com.example.challenge.data.repository

import com.example.challenge.data.common.HandleResponse
import com.example.challenge.data.common.Resource
import com.example.challenge.data.mapper.asResource
import com.example.challenge.data.mapper.toDomain // Corrected import
import com.example.challenge.data.model.log_in.LogInRequest
import com.example.challenge.data.service.log_in.LogInService
import com.example.challenge.domain.model.GetToken
import com.example.challenge.domain.repository.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogInRepositoryImpl @Inject constructor(
    private val logInService: LogInService,
    private val handleResponse: HandleResponse,
) : LogInRepository {

    override suspend fun logIn(email: String, password: String): Flow<Resource<GetToken>> {
        return handleResponse.safeApiCall {
            logInService.logIn(LogInRequest(email = email, password = password))
        }.asResource { logInDto -> 
            logInDto.toDomain()
        }
    }
}