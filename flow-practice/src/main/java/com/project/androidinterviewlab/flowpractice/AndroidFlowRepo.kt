package com.project.androidinterviewlab.flowpractice

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

class AndroidFlowRepo {

    //cold Flow because the data layer should expose a stream of data, without owning UI state or UI lifecycle.
    // The ViewModel decides how that stream becomes UI state.

    fun observeUsers(): Flow<List<String>> = flow {

        println("Repository STARTED")

        delay(1000.milliseconds)

        emit(listOf("Alice", "Bob"))

        delay(3000.milliseconds)
        throw RuntimeException("runtime error")

//        emit(listOf("Alice", "Bob", "Charlie"))
//
//        println("Repository FINISHED")
    }

    fun searchUsers(query: String): Flow<List<String>> = flow {

        emit(listOf("Alice", "Bob"))
    }
}