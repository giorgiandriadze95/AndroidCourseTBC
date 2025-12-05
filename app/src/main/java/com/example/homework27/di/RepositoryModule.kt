package com.example.homework27.di

import com.example.homework27.data.remote.WorkspacesApiService
import com.example.homework27.data.repository.WorkspacesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideWorkspacesRepository(
        apiService: WorkspacesApiService
    ): WorkspacesRepository {
        return WorkspacesRepository(apiService)
    }
}