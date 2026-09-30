package com.project.network_data_practice.data

data class User (
    val id: Int,
    val name: String,
    val email: String
)

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        email = email
    )
}