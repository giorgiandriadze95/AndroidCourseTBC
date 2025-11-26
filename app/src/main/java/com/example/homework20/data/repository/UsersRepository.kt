package com.example.homework20.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.homework20.data.dto.UserDto
import com.example.homework20.data.paging.UsersPagingSource
import com.example.homework20.data.service.AuthApi
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UsersRepository @Inject constructor(
    private val api: AuthApi
) {

    fun getUsers(): Flow<PagingData<UserDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 6,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { UsersPagingSource(api) }
        ).flow
    }
}