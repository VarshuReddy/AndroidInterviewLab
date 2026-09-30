package com.project.network_data_practice.di

import android.content.Context
import androidx.room.Room
import com.project.network_data_practice.data.AppDataBase
import com.project.network_data_practice.data.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDataBase {
        return Room.databaseBuilder(
            context,
            AppDataBase::class.java,
            "app_database"
        ).build()
    }

    @Provides
    fun provideUserDao(
        database: AppDataBase
    ): UserDao {
        return database.userDao()
    }
}