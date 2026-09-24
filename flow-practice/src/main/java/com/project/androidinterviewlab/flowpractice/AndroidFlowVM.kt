package com.project.androidinterviewlab.flowpractice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

/**
 * keeping in background for more than 5s has started repo again
 * stateIn()
 *
 * doesn't mean:
 *
 * Repository runs once
 *        ↓
 * never runs again
 *
 * It means roughly:
 *
 * StateFlow exists for ViewModel lifetime
 *
 * Upstream:
 *     active when subscribed
 *     ↓
 *     no subscribers
 *     ↓
 *     wait 5 sec
 *     ↓
 *     stop
 *
 * The StateFlow itself remains available.
 *
 * The upstream sharing can stop and restart.
 */

class AndroidFlowVM : ViewModel() {

    private val repository = AndroidFlowRepo()

    /*val users: StateFlow<List<String>> =
        repository.observeUsers()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )*/
    val uiState : StateFlow<UserUiState> = repository.observeUsers()
        .map<List<String>, UserUiState> {
        UserUiState.Success(it)
         } .catch { exception ->
        emit(
            UserUiState.Error(
                exception.message ?: "Something went wrong"
            )
        )
             }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserUiState.Loading
        )

    private val _events = MutableSharedFlow<UiEvent>()

    val events: SharedFlow<UiEvent> = _events

    fun saveUser() {
        viewModelScope.launch {
            // pretend save
            delay(500.milliseconds)

            _events.emit(
                UiEvent.ShowSnackbar("User saved successfully")
            )
        }
    }

    private  val query = MutableStateFlow("")
    fun updateQuery(value: String) {
        query.value = value
    }
    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val searchResults =
        query
            .debounce(300.milliseconds)
            .distinctUntilChanged()
            .flatMapLatest { query ->
                repository.searchUsers(query)
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )

}
sealed interface UserUiState {

    data object Loading : UserUiState

    data class Success(
        val users: List<String>
    ) : UserUiState

    data class Error(
        val message: String
    ) : UserUiState
}

sealed interface UiEvent {
    data class ShowSnackbar(
        val message: String
    ) : UiEvent

    data object NavigateToHome : UiEvent
}