package com.project.network_data_practice.views

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.network_data_practice.data.User
import com.project.network_data_practice.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class UserViewmodel @Inject constructor(val repository: UserRepository): ViewModel() {

    private var  _uistate = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState : StateFlow<UserUiState> = _uistate.asStateFlow()

    fun loadUsers(){
        viewModelScope.launch {
            try{
                val users = repository.getUsers()
                _uistate.value = UserUiState.Success(users)
            }catch (e: Exception
            ){
                _uistate.value = UserUiState.Error(e.message?:"Network fail")
            }

        }
    }

    val users: StateFlow<List<User>> =
        repository.observeUsers()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

}