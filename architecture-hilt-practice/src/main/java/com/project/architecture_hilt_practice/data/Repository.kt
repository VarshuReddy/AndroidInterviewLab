package com.project.architecture_hilt_practice.data

import com.project.architecture_hilt_practice.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


interface Repository {
// no suspend in cold flow as it happens in collect
     fun getUsers(): Flow<List<User>>
     fun searchUsers(q: String) : Flow<List<User>>
     suspend fun deleteUser(id: Int)

}
