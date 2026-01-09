package com.example.challenge.domain.usecase

import com.example.challenge.domain.repository.ConnectionsRepository
import javax.inject.Inject

class GetConnectionsUseCase @Inject constructor(private val connectionsRepository: ConnectionsRepository) {

    suspend operator fun invoke() = connectionsRepository.getConnections()
}