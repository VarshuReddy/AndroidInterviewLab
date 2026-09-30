package com.project.network_data_practice.data

import android.R.attr.version
import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Because Room is going to generate the actual implementation of the database for us.
 * We are basically saying:
 * “This is the structure of my database. Room, you create the actual working database class.”
 * We don't do:
 * AppDatabase()
 * Instead Room does:
 * Room.databaseBuilder(...)
 * and generates the implementation behind the scenes.
 */
@Database(
    entities = [UserEntity::class],
    version = 1
)
abstract class AppDataBase : RoomDatabase(){
    abstract fun userDao(): UserDao
}