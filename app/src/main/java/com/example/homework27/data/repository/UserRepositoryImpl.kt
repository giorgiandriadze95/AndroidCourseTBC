package com.example.homework27.data.repository

import com.example.homework27.data.common.HandleResponse
import com.example.homework27.data.common.Resource
import com.example.homework27.data.local.dao.UserDao
import com.example.homework27.data.mapper.toDomain
import com.example.homework27.data.mapper.toEntity
import com.example.homework27.data.remote.api.UserApiService
import com.example.homework27.domain.model.User
import com.example.homework27.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val apiService: UserApiService,
    private val userDao: UserDao,
    private val handleResponse: HandleResponse
) : UserRepository {

    override fun getUsers(): Flow<List<User>> {
        return userDao.getAllUsers().map { it.toDomain() }
    }

    override suspend fun fetchAndSaveUsers(isOnline: Boolean) {
        if (isOnline) {
            val response = apiService.getUsers()
            when (val resource = handleResponse.handle(response)) {
                is Resource.Success -> {
                    val entities = resource.data.toEntity()
                    userDao.insertAll(entities)
                }

                is Resource.Error -> {

                }

                else -> {}
            }
        }
    }
}