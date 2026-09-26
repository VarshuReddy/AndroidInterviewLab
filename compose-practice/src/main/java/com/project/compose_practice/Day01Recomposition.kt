package com.project.compose_practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.project.compose_practice.ui.theme.AndroidInterviewLabTheme

/**
 * State drives UI.
 *                  reads
 * Counter ───────────────────→ count
 *
 * count changes
 *       ↓
 * Compose knows Counter depends on it
 *       ↓
 * Counter becomes eligible for recomposition
 *
 * If the state changes, Compose looks for all Composables that read that specific state and invalidates them.
 * If your UI does not reference the state,
 * there is no read subscription, and Compose skips recomposing that part of the tree.
 *
 * --------------------------------------------------------------------------------------------------
 * remember is about surviving recomposition.It is not primarily about making something mutable.
 * mutableStateOf() makes the value observable by Compose.
 * remember makes the state object survive recomposition.
 * --------------------------------------------------------------------------------------------------
 * State read → Compose records the dependency → state changes → dependent composition can recompose.
 *
 * Invalidation → request/mark for recomposition
 * Recomposition → actually executing composable code again to determine the new UI
 */
@Composable
fun Counter(){
    var count by remember { mutableStateOf(0) }
    println("Counter recomposed")
    Column(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()) {
        Text("Count $count")  // when $count is removed the recompose didnt happen
        Button(
            onClick = { count += 1 } //everytime i click its recomposed if ui is there to change
        ) {
            Text("Increment")
        }
        Child(count)
    }
}

@Composable
fun Child(count: Int ) {
    println("Child recomposed")
    Text("Count $count")   // both parent and child recomposed
}
@Preview(showBackground = true)
@Composable
fun CounterPreview() {
    AndroidInterviewLabTheme {
        Counter()
    }
}