package com.example.homework20.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.homework20.data.model.UserDto
import com.example.homework20.data.service.AuthApi
import javax.inject.Inject

class UsersPagingSource @Inject constructor(
    private val api: AuthApi
) : PagingSource<Int, UserDto>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UserDto> {
        return try {
            val page = params.key ?: 1
            val response = api.getUsers(page)

            if (response.isSuccessful) {
                val body = response.body()!!
                val nextKey = if (body.data.isEmpty()) null else page + 1

                LoadResult.Page(
                    data = body.data,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = nextKey
                )
            } else {
                LoadResult.Error(Exception("Error: ${response.code()}"))
            }

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, UserDto>): Int? {
        return state.anchorPosition
    }
}