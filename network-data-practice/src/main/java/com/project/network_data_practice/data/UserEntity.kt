package com.project.network_data_practice.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "users")
data class UserEntity (
    val id:Int,
    val name: String,
    val email:String
)

fun UserDto.toEntity() = UserEntity(
    id = id,
    name = name,
    email = email
)

fun UserEntity.toDomain() = User(
    id = id,
    name = name,
    email = email
)

@Dao
interface UserDao{

    @Query("SELECT * from users")
    fun observeUsers(): Flow<List<UserEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(
        users :List<UserEntity>
    )

    @Query("DELETE from users")
    suspend fun deleteUser()
}