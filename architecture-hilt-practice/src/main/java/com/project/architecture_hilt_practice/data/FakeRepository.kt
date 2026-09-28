package com.project.architecture_hilt_practice.data

import com.project.architecture_hilt_practice.model.User
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

class FakeUserRepo : Repository{
    override fun getUsers(): Flow<List<User>> = flow {
        delay(1500.milliseconds)

        emit(listOf(User(1,"Alice","Android Dev"),
            User(2,"Bob","Backend Dev"),
            User(3,"Charlie","Cloud Dev")))
    }

}