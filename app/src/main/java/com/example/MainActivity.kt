package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.example.ui.StudioViewModel
import com.example.ui.YousraStudioApp
import com.example.ui.theme.YousraStudioTheme

class MainActivity : ComponentActivity() {
    private val viewModel: StudioViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
                viewModel.refreshInstalledApps()
            }
            YousraStudioTheme {
                YousraStudioApp(viewModel = viewModel)
            }
        }
    }
}
