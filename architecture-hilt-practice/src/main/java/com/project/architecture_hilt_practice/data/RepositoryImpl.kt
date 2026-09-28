package com.project.architecture_hilt_practice.data

import com.project.architecture_hilt_practice.model.User
import jakarta.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

/**
 * @Inject : Tell Hilt how to construct the implementation:
 * That's basically saying:
 * "Hilt, you're allowed to create this class."
 * Then we need to tell Hilt that:
 * UserRepository → UserRepositoryImpl
 */
class RepositoryImpl @Inject constructor() : Repository {
    private val users = listOf(
        User(1, "Alice", "Android Developer"),
        User(2, "Bob", "Backend Developer"),
        User(3, "Charlie", "Designer"),
        User(4, "David", "Android Developer"),
        User(5, "Alicia", "IOS Developer"),
        User(6, "Alexa", "Designer"),
        User(7, "Alexander", "HR"),
        User(8, "Bobby", "Backend Developer"),
        User(9, "Chaz", "Android Developer"),


        )
    override fun getUsers(): Flow<List<User>> = flow {
        delay(500.milliseconds)
        emit(users)
    }

    override fun searchUsers(q: String): Flow<List<User>> = flow{
        delay(1000.milliseconds)
        emit( users.filter { it.name.contains(q) })

    }

    override suspend fun deleteUser(id: Int) {

    }

}