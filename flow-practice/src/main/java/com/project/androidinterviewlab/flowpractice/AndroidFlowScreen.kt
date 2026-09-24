package com.project.androidinterviewlab.flowpractice

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collect

/**
 * collectAsStateWithLifecycle:
 * "Collect this Flow as Compose state while respecting the Android lifecycle."
 */
@Composable
fun AndroidFlowScreen(
    viewModel: AndroidFlowVM
) {
    /*second collector doesn't start repo 2nd time when statein is used:
                  Repository Flow
                    ↓
                 stateIn
                    ↓
               StateFlow
                  ↙   ↘
                UI A   UI B
       stateIn is sharing the upstream.So both collectors are subscribers to the same StateFlow.
       The repository doesn't need to create two upstream executions.

                   Repository
                  │
                  │ cold Flow
                  │
                  ├────────→ Collector A
                  │
                  └────────→ Collector B

               Cold Flow starts its upstream execution for each collector.
               Collector A
                   ↓
               Repository Flow executes

               Collector B
                   ↓
               Repository Flow executes AGAIN

               Therefore:
               🔥 Repository STARTED
               🔥 Repository STARTED

               */
   /*
   val users by viewModel.users.collectAsStateWithLifecycle(initialValue = emptyList()) //this is the subscriber
    LaunchedEffect(Unit) {
        viewModel.users.collect {
            println("SECOND COLLECTOR: $it")
        }
    }

    Column {
        users.forEach { user ->
            Text(text = user)
        }
    }
    */

    LaunchedEffect(Unit) {
        viewModel.saveUser()
    }
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    when(val currentState = state){
        UserUiState.Loading -> {
            Text("Loading...")
        }

        is UserUiState.Success -> {
            Column {
                currentState.users.forEach { user ->
                    Text(user)
                }
            }
        }

        is UserUiState.Error -> {
            Text("Error: ${currentState.message}")
        }
    }
    LaunchedEffect("collector1") {
        viewModel.events.collect {
            println("COLLECTOR 1: $it")
        }
    }

    LaunchedEffect("collector2") {
        viewModel.events.collect {
            println("COLLECTOR 2: $it")
        }
    }
}