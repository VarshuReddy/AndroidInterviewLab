package com.project.network_data_practice.di

import com.project.network_data_practice.repository.UserRepository
import com.project.network_data_practice.repository.UserRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

//Hilt needs to know:
//When someone asks for UserRepository, which implementation should I provide?
/**
 * @InstallIn(SingletonComponent::class)
 *
 * Means the dependencies belong to the application-level Hilt component.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds  //Use when you're telling Hilt: Interface → Implementation
    @Singleton   //Means Hilt maintains one instance within the relevant SingletonComponent scope.
                    // one Retrofit instance one UserApi instance one Repository instance within the application component.
    abstract fun bindUserRepository(
        impl: UserRepositoryImpl
    ): UserRepository
}