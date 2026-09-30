package com.project.network_data_practice.repository

import com.project.network_data_practice.data.CreateUserRequest
import com.project.network_data_practice.data.User
import com.project.network_data_practice.data.UserDto
import kotlinx.coroutines.flow.Flow

/**
 * Why the interface?
 * The repository abstracts the data source from the ViewModel.
 * The VM doesn't need to know whether data comes from Retrofit, Room, cache, or another source.
 */
interface UserRepository {
    suspend fun getUsers() :List<User>
    suspend fun getUser(id:Int) :User
    suspend fun createUser(data: CreateUserRequest) : UserDto

    fun observeUsers(): Flow<List<User>>

    suspend fun refreshUsers()
}