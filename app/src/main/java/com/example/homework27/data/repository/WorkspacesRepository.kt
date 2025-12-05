package com.example.homework27.data.repository

import com.example.homework27.data.model.WorkspaceDto
import com.example.homework27.data.remote.WorkspacesApiService
import javax.inject.Inject

class WorkspacesRepository @Inject constructor(
    private val apiService: WorkspacesApiService
) {
    suspend fun getWorkspaces(): List<WorkspaceDto> {
        val response = apiService.getWorkspaces()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw Exception("Failed to fetch workspaces: ${response.code()}")
        }
    }
}