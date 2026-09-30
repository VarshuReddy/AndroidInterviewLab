package com.project.network_data_practice.data

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * the Retrofit call can be executed as a suspending operation.
 * So later our ViewModel/repository can do:
 * viewModelScope.launch {
 *     api.getUsers()
 * }
 * without blocking the UI thread.
 * Retrofit handles the actual network operation.
 * ------------------------------------------------------------------------------
 *
 */
interface UserApi {
    @GET
    suspend fun getUsers():List<UserDto>

    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): UserDto

    @GET("users")
    suspend fun searchUsers(
        @Query("name") name: String
    ): List<UserDto>

    @POST("users")
    suspend fun createUser(
        @Body user: CreateUserRequest
    ): UserDto
}