package com.project.androidinterviewlab

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import com.project.androidinterviewlab.ui.theme.AndroidInterviewLabTheme

@Composable
fun Counter() {
    var count by remember { mutableStateOf(0) }
    println("Counter recomposed")
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Count : $count")
        Button(
            onClick = { count += 1 }
        ) {
            Text("Increment")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CounterPreview() {
    AndroidInterviewLabTheme {
        Counter()
    }
}
