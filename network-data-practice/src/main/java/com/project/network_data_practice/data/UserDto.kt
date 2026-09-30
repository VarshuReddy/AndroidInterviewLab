package com.project.network_data_practice.data

/**
 * This represents the JSON response.
 * this is a network representation, not necessarily our application's domain model.
 */
data class UserDto (
    val id:Int ,
    val name:String,
    val username:String,
    val email:String
)

data class CreateUserRequest(
    val name: String,
    val email: String
)