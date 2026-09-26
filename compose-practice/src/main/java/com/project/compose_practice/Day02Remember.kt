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
/**
 * the better answer for an expensive calculation that only needs to rerun when its inputs change.
 *
 * For example:
 *
 * val result = remember(input) {
 *     veryExpensiveCalculation(input)
 * }
 *
 * Use:
 *
 * remember(input) When you want to cache a calculation until its keys change.
 *------------------
 * derivedStateOf {
 *     ...
 * }
 *
 * when you have frequently changing Compose state but the derived result changes less frequently.
 */