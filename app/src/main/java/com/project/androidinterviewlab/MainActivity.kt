package com.project.androidinterviewlab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.project.androidinterviewlab.flowpractice.AndroidFlowScreen
import com.project.androidinterviewlab.flowpractice.AndroidFlowVM
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: AndroidFlowVM = viewModel()
            AndroidFlowScreen(
                viewModel = viewModel
            )
        }
    }
}