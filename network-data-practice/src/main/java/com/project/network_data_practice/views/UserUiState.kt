package com.project.network_data_practice.views

import com.project.network_data_practice.data.UserDto

sealed interface UserUiState {
    data object Loading : UserUiState

    data class Success(
        val users: List<UserDto>
    ) : UserUiState

    data class Error(
        val message: String
    ) : UserUiState

}