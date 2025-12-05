package com.example.homework27.data.remote

import com.example.homework27.data.model.WorkspaceDto
import retrofit2.Response
import retrofit2.http.GET

interface WorkspacesApiService {

    @GET("v1/e3215354-6784-4bae-9bb9-25b393609716")
    suspend fun getWorkspaces(): Response<List<WorkspaceDto>>
}