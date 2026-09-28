package com.project.architecture_hilt_practice.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.architecture_hilt_practice.data.Repository
import com.project.architecture_hilt_practice.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

/**
 * UserViewModel needs UserRepository
 *                 ↓
 * AppModule says:
 * UserRepository → UserRepositoryImpl
 *                 ↓
 * Hilt creates UserRepositoryImpl
 *                 ↓
 * injects it into UserViewModel
 */
@HiltViewModel
class UserViewModel @Inject constructor(
    private val repo: Repository
): ViewModel(){
    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> =_uiState.asStateFlow()

    init {
        loadUsers()
    }
    private var job : Job? = null
    fun loadUsers(){

        if(job?.isActive == true) return
        job = viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try{
                repo.getUsers().collect {users->
                    _uiState.value = UserUiState.Success(users)
                }
            }
            catch (e: CancellationException) {
                throw e
            }catch (e: Exception){
                    _uiState.value = UserUiState.Error(" Something went wrong ")
                }

        }
    }


    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    fun onSearchQueryChanged(value: String) {
        _query.value = value
    }

    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val searchResults: StateFlow<List<User>> =
        query
            .debounce(300.milliseconds) //without debounce you'd potentially trigger multiple searches.It waits until the user stops typing for 300 ms
            .distinctUntilChanged()
            .flatMapLatest { query -> //flatMapLatest means the latest upstream value gets its own inner Flow, and the previous inner Flow is cancelled.
                repo.searchUsers(query)
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )


    fun onEvent(event: UserEvent){
        when(event){
            is UserEvent.Retry -> loadUsers()
            else -> {

            }
        }


    }

}