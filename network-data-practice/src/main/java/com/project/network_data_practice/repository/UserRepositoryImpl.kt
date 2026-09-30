package com.project.network_data_practice.repository

import com.project.network_data_practice.data.CreateUserRequest
import com.project.network_data_practice.data.RetrofitInstance.api
import com.project.network_data_practice.data.User
import com.project.network_data_practice.data.UserApi
import com.project.network_data_practice.data.UserDao
import com.project.network_data_practice.data.UserDto
import com.project.network_data_practice.data.toDomain
import com.project.network_data_practice.data.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Hilt now knows:
 * To create UserRepositoryImpl, give it a UserApi.
 * And we already told Hilt how to create UserApi.
 */
class UserRepositoryImpl @Inject constructor(val api: UserApi,val dao : UserDao): UserRepository {
    override suspend fun getUsers(): List<User> {
        return api.getUsers().map { it.toDomain() }
    }

    override suspend fun getUser(id: Int): User {
       return api.getUser(id).toDomain()
    }

    override suspend fun createUser(data: CreateUserRequest): UserDto {
        return api.createUser(data)
    }
    override fun observeUsers(): Flow<List<User>> =
        dao.observeUsers()
            .map { entities ->
                entities.map { it.toDomain() }
            }

    override suspend fun refreshUsers() {
        val users = api.getUsers()

        dao.insertUsers(
            users.map { it.toEntity() }
        )
    }
}