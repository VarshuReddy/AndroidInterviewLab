package com.project.network_data_practice.views

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
private fun UserScreen(){
    val viewmodel : UserViewmodel = hiltViewModel()
    val uiState by viewmodel.uiState
        .collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewmodel.loadUsers()
    }

    when (val state = uiState) {

        UserUiState.Loading -> {
            CircularProgressIndicator()
        }

        is UserUiState.Success -> {
            LazyColumn {
                items(
                    items = state.users,
                    key = { it.id }
                ) { user ->

                    Text(
                        text = user.name
                    )
                }
            }
        }

        is UserUiState.Error -> {
            Text(text = state.message)
        }
    }
}