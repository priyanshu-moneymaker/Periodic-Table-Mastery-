package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.PeriodicMasteryApp
import com.example.ui.theme.PeriodicMasteryTheme
import com.example.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            val profile by viewModel.profile.collectAsStateWithLifecycle()
            PeriodicMasteryTheme(darkTheme = profile.darkMode) {
                PeriodicMasteryApp(viewModel = viewModel)
            }
        }
    }
}
