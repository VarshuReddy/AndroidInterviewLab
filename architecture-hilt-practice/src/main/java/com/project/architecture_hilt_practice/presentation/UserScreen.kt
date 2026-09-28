package com.project.architecture_hilt_practice.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.project.architecture_hilt_practice.data.FakeUserRepo
import com.project.architecture_hilt_practice.ui.theme.AndroidInterviewLabTheme

@Composable
fun UserScreen(viewModel: UserViewModel = hiltViewModel()) {

    val userState by viewModel.uiState.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Users")
        TextField(
            value = query,
            onValueChange = viewModel::onSearchQueryChanged,
            modifier = Modifier.fillMaxWidth()
        )
        when (val state = userState) {
            UserUiState.Loading -> {
                CircularProgressIndicator()
            }

            is UserUiState.Success -> {
                LazyColumn() {
                    items(items = state.users, key = { it.id }) { user ->
                        Column {
                            Text(user.name)
                            Text(user.role)
                        }
                    }
                }
            }

            else -> {
                Text(("Error"))
                Button(onClick = { viewModel.onEvent(UserEvent.Retry) }) {
                    Text("Retry")
                }
            }
    }
   }
}

