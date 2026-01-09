package com.example.challenge.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    // No need to provide UseCases with @Provides
    // Hilt can create them automatically if they have @Inject in their constructor
}