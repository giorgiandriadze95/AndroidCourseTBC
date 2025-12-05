package com.example.homework27.domain.usecase

import com.example.homework27.data.model.WorkspaceDto
import com.example.homework27.data.repository.WorkspacesRepository
import javax.inject.Inject

class GetWorkspacesUseCase @Inject constructor(
    private val repository: WorkspacesRepository
) {
    suspend fun invoke(): List<WorkspaceDto> {
        return repository.getWorkspaces()
    }
}