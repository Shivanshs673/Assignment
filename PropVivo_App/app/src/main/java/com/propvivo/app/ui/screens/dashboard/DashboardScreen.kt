package com.propvivo.app.ui.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.propvivo.app.data.model.UserRole
import com.propvivo.app.ui.viewmodel.AuthViewModel
import com.propvivo.app.ui.viewmodel.TaskViewModel
import com.propvivo.app.ui.viewmodel.TimeTrackingViewModel
import com.propvivo.app.ui.viewmodel.QueryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToTasks: () -> Unit,
    onNavigateToTimeTracking: () -> Unit,
    onNavigateToQueries: () -> Unit,
    onNavigateToReports: () -> Unit,
    authViewModel: AuthViewModel = hiltViewModel(),
    taskViewModel: TaskViewModel = hiltViewModel(),
    timeTrackingViewModel: TimeTrackingViewModel = hiltViewModel(),
    queryViewModel: QueryViewModel = hiltViewModel()
) {
    val authState by authViewModel.uiState.collectAsState()
    val taskState by taskViewModel.uiState.collectAsState()
    val timeTrackingState by timeTrackingViewModel.uiState.collectAsState()
    val queryState by queryViewModel.uiState.collectAsState()

    val user = (authState as? com.propvivo.app.ui.state.AuthUiState.Success)?.user

    LaunchedEffect(user) {
        user?.let { userInfo ->
            timeTrackingViewModel.initialize(userInfo.id)
            if (userInfo.role == UserRole.SUPERIOR) {
                queryViewModel.loadQueries()
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Welcome, ${user?.fullName ?: "User"}!",
                style = MaterialTheme.typography.headlineMedium
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Role: ${user?.role?.name ?: "Unknown"}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Quick Actions
        item {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Quick Actions",
                        style = MaterialTheme.typography.titleMedium
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        QuickActionButton(
                            icon = Icons.Default.List,
                            label = "Tasks",
                            onClick = onNavigateToTasks
                        )
                        
                        QuickActionButton(
                            icon = Icons.Default.AccessTime,
                            label = "Time",
                            onClick = onNavigateToTimeTracking
                        )
                        
                        QuickActionButton(
                            icon = Icons.Default.Chat,
                            label = "Queries",
                            onClick = onNavigateToQueries
                        )
                        
                        QuickActionButton(
                            icon = Icons.Default.BarChart,
                            label = "Reports",
                            onClick = onNavigateToReports
                        )
                    }
                }
            }
        }

        // Employee Dashboard
        if (user?.role == UserRole.EMPLOYEE) {
            item {
                EmployeeDashboardContent(
                    timeTrackingState = timeTrackingState,
                    taskState = taskState
                )
            }
        }

        // Superior Dashboard
        if (user?.role == UserRole.SUPERIOR) {
            item {
                SuperiorDashboardContent(
                    taskState = taskState,
                    queryState = queryState,
                    onQueryClick = { queryId -> onNavigateToQueries() } // Simplified for now
                )
            }
        }
    }
}

@Composable
private fun SuperiorDashboardContent(
    taskState: com.propvivo.app.ui.state.TaskUiState,
    queryState: com.propvivo.app.ui.state.QueryUiState,
    onQueryClick: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Team Overview",
                style = MaterialTheme.typography.titleMedium
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DashboardMetric(
                    label = "Total Tasks",
                    value = "${taskState.tasks.size}",
                    icon = Icons.Default.List
                )
                
                DashboardMetric(
                    label = "Active Tasks",
                    value = "${taskState.tasks.count { it.status.name == "IN_PROGRESS" }}",
                    icon = Icons.Default.PlayArrow
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Recent Queries",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (queryState.isLoading) {
                CircularProgressIndicator()
            } else if (queryState.error != null) {
                Text(text = queryState.error, color = MaterialTheme.colorScheme.error)
            } else if (queryState.queries.isEmpty()) {
                Text(text = "No queries found.")
            } else {
                LazyColumn(
                    modifier = Modifier.height(200.dp) // Limit height to avoid excessive scrolling
                ) {
                    items(queryState.queries.take(5)) { query ->
                        QueryCard(query = query, onClick = { onQueryClick(query.id) })
                    }
                }
            }
        }
    }
}
