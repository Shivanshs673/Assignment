package com.propvivo.app.ui.screens.reports

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.propvivo.app.ui.viewmodel.ReportViewModel

@Composable
fun ReportsScreen(
    viewModel: ReportViewModel = hiltViewModel()
) {
    val reportState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadAttendanceReport()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text(
                text = "Attendance Report",
                style = MaterialTheme.typography.headlineMedium
            )
            
            Spacer(modifier = Modifier.height(16.dp))
        }

        if (reportState.isLoading) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        } else if (reportState.error != null) {
            item {
                Card {
                    Text(
                        text = reportState.error!!,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        } else {
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Total Work Hours: ${reportState.attendanceReport?.totalWorkHours}")
                    Text(text = "Total Break Hours: ${reportState.attendanceReport?.totalBreakHours}")
                }
            }
            items(reportState.attendanceReport?.timeLogs ?: emptyList()) { timeLog ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Task: ${timeLog.taskTitle}")
                        Text(text = "Duration: ${timeLog.totalHours} hours")
                    }
                }
            }
        }
    }
}