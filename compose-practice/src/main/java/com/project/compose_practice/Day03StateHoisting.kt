package com.project.compose_practice

import androidx.compose.material3.SearchBar
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/**
 * State hoisting is moving state from a composable to its caller, making the composable stateless and reusable.
 * The classic pattern is:
 * value: T
 * onValueChange: (T) -> Unit
 *
 * This gives us:
 *
 *           owns state
 *               ↓
 *         SearchScreen
 *           ↓       ↑
 *        value    event
 *           ↓       ↑
 *         SearchBar
 *
 * The child displays state and emits events.
 * It doesn't own the state.
 *
 * I want a reusable search bar:
 *
 * Screen
 *    ↓
 * SearchBar
 *
 * I don't want SearchBar deciding where its state lives.
 */

@Composable
fun SearchScreen() {

    var query by rememberSaveable {
        mutableStateOf("")
    }

    SearchBar(
        query = query,
        onQueryChange = {
            query = it
        }
    )
}

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit
) {
    TextField(
        value = query,
        onValueChange = onQueryChange
    )
}
/**

Typical pattern
class SearchViewModel : ViewModel() {

    var query by mutableStateOf("")
        private set

    fun onQueryChange(newQuery: String) {
        query = newQuery
        // trigger/update search logic here
    }
}

Then:

@Composable
fun SearchScreen(
    viewModel: SearchViewModel = viewModel()
) {
    SearchBar(
        query = viewModel.query,
        onQueryChange = viewModel::onQueryChange
    )
}

And the reusable child:
@Composable
fun SearchBar(
query: String,
onQueryChange: (String) -> Unit
) {
TextField(
value = query,
onValueChange = onQueryChange
)
}

The flow is:

User types
↓
SearchBar
↓ event
ViewModel.onQueryChange()
↓
ViewModel updates state / performs search
↓
Compose observes state
↓
UI recomposes
        */