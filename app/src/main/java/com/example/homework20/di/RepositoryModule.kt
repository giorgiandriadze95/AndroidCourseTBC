package com.example.homework20.di

import com.example.homework20.data.repository.AuthRepository
import com.example.homework20.data.repository.AuthRepositoryImpl
import com.example.homework20.data.service.AuthApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(
        api: AuthApi
    ): AuthRepository = AuthRepositoryImpl(api)
}

