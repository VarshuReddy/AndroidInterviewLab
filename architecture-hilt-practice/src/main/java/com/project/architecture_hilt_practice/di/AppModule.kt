package com.project.architecture_hilt_practice.di

import com.project.architecture_hilt_practice.data.Repository
import com.project.architecture_hilt_practice.data.RepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Whenever something asks for UserRepository,
 * give it UserRepositoryImpl.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    @Binds
    abstract fun bindRepository(impl: RepositoryImpl) : Repository
}