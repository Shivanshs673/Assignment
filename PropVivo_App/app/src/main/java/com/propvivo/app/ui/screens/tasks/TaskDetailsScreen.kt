package com.propvivo.app.ui.screens.tasks

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.propvivo.app.ui.viewmodel.TaskViewModel
import com.propvivo.app.ui.viewmodel.TimeTrackingViewModel

@Composable
fun TaskDetailsScreen(
    taskId: String,
    onNavigateToQueries: () -> Unit,
    taskViewModel: TaskViewModel = hiltViewModel(),
    timeTrackingViewModel: TimeTrackingViewModel = hiltViewModel()
) {
    val taskState by taskViewModel.uiState.collectAsState()
    val timeTrackingState by timeTrackingViewModel.uiState.collectAsState()

    LaunchedEffect(taskId) {
        taskViewModel.loadTask(taskId)
    }

    val task = taskState.tasks.find { it.id == taskId }

    if (task != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = task.title ?: "Task Details", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = task.description ?: "", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { timeTrackingViewModel.startTimer(task.id, task.title ?: "Untitled Task") },
                    enabled = !timeTrackingState.isTimerRunning
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Start")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Start")
                }
                Button(
                    onClick = { timeTrackingViewModel.pauseTimer() },
                    enabled = timeTrackingState.isTimerRunning && !timeTrackingState.isTimerPaused
                ) {
                    Icon(Icons.Default.Pause, contentDescription = "Pause")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Pause")
                }
                Button(
                    onClick = { timeTrackingViewModel.resumeTimer() },
                    enabled = timeTrackingState.isTimerPaused
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Resume")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Resume")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { timeTrackingViewModel.stopTimer() },
                enabled = timeTrackingState.isTimerRunning
            ) {
                Icon(Icons.Default.Stop, contentDescription = "Stop")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Stop")
            }
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onNavigateToQueries) {
                Text("View Queries")
            }
        }
    } else {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
} 