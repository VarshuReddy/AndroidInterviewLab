package com.project.network_data_practice.di

import com.project.network_data_practice.data.UserApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) //the dependencies belong to the application-level Hilt component.
object NetworkModule {

    @Singleton
    @Provides  //Use when you construct the object yourself.
    fun provideRetrofit(): Retrofit{
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideUserApi(
        retrofit: Retrofit
    ): UserApi {

        return retrofit.create(UserApi::class.java)
    }
    /**
     * Hilt sees:
     * UserApi needs Retrofit.
     * And we already told Hilt:
     * @Provides
     * fun provideRetrofit(): Retrofit
     * So Hilt builds:
     * Retrofit
     *    ↓
     * UserApi
     */
}