package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.CourseProgressStore
import com.example.ui.screens.RagAcademyScreen
import com.example.ui.theme.RagAcademyTheme
import com.example.viewmodel.RagCourseViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        setContent {
            val progressStore = remember(applicationContext) {
                CourseProgressStore(applicationContext)
            }
            val viewModel: RagCourseViewModel = viewModel(
                factory = RagCourseViewModel.Factory(progressStore)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            RagAcademyTheme(themeMode = uiState.themeMode) {
                RagAcademyScreen(
                    uiState = uiState,
                    viewModel = viewModel,
                )
            }
        }
    }
}
