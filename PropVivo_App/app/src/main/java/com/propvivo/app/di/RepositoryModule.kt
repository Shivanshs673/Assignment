package com.propvivo.app.di

import com.propvivo.app.data.repository.AuthRepositoryImpl
import com.propvivo.app.data.repository.TaskRepositoryImpl
import com.propvivo.app.data.repository.TimeTrackingRepositoryImpl
import com.propvivo.app.domain.repository.AuthRepository
import com.propvivo.app.domain.repository.TaskRepository
import com.propvivo.app.domain.repository.TimeTrackingRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindTaskRepository(
        taskRepositoryImpl: TaskRepositoryImpl
    ): TaskRepository

    @Binds
    @Singleton
    abstract fun bindTimeTrackingRepository(
        timeTrackingRepositoryImpl: TimeTrackingRepositoryImpl
    ): TimeTrackingRepository
} 