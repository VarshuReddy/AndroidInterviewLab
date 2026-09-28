package com.project.architecture_hilt_practice.presentation

import com.project.architecture_hilt_practice.model.User

sealed interface UserUiState {
    data class Success(val users: List<User>): UserUiState
    data class Error( val error: String) : UserUiState
    data object Loading : UserUiState
}

sealed interface UserEvent{
    data class Search(val query:String): UserEvent
    data object Retry : UserEvent
}