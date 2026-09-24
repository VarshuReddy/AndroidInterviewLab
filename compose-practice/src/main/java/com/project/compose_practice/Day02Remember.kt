package com.project.compose_practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur

/**
 * Situation                                     remember                 rememberSaveable
 * Normal recomposition                           Yes                        Yes
 * Activity recreation after rotation             No                        Usually Yes
 * Supported system-initiated process recreation  No                        Usually Yes
 * User force-stops the app                       No guarantee              No guarantee
 *
 * ---------------------------------------------------------------------------------------------------
 * rememberSaveable saves/restores UI state using the saved-state mechanism associated
 * with the relevant composition/lifecycle owner.
 * it adds serialization overhead,has strict data-type limitations, and consumes more memory than a simple
 *
 * Use remember for fast, short-lived UI calculations or local component states that can safely reset.
 */

@Composable
fun NameScreen() {

    var name by rememberSaveable {
        mutableStateOf("")
    }

    println("recompose")
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        TextField(
            value = name,
            onValueChange = {
                name = it
            }
        )
        Text("Hello $name")
    }
}