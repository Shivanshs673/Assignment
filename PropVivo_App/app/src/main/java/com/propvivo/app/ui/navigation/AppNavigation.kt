package com.propvivo.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.propvivo.app.ui.screens.auth.LoginScreen
import com.propvivo.app.ui.screens.dashboard.DashboardScreen
import com.propvivo.app.ui.screens.tasks.TaskListScreen
import com.propvivo.app.ui.screens.tasks.TaskDetailsScreen
import com.propvivo.app.ui.screens.tasks.CreateTaskScreen
import com.propvivo.app.ui.screens.timetracking.TimeTrackingScreen
import com.propvivo.app.ui.screens.timetracking.TimerScreen
import com.propvivo.app.ui.screens.queries.QueryListScreen
import com.propvivo.app.ui.screens.queries.CreateQueryScreen
import com.propvivo.app.ui.screens.reports.ReportsScreen
import com.propvivo.app.ui.screens.profile.ProfileScreen
import com.propvivo.app.ui.viewmodel.AuthViewModel
import com.propvivo.app.ui.components.BottomNavigationBar
import com.propvivo.app.ui.components.TopAppBar

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val authState by authViewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            if (authState is com.propvivo.app.ui.state.AuthUiState.Success && 
                (authState as com.propvivo.app.ui.state.AuthUiState.Success).isLoggedIn) {
                TopAppBar(
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(NavRoutes.LOGIN) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (authState is com.propvivo.app.ui.state.AuthUiState.Success && 
                (authState as com.propvivo.app.ui.state.AuthUiState.Success).isLoggedIn) {
                BottomNavigationBar(navController = navController)
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = if (authState is com.propvivo.app.ui.state.AuthUiState.Success && 
                                   (authState as com.propvivo.app.ui.state.AuthUiState.Success).isLoggedIn) {
                NavRoutes.DASHBOARD
            } else {
                NavRoutes.LOGIN
            },
            modifier = Modifier.padding(paddingValues)
        ) {
            // Authentication
            composable(NavRoutes.LOGIN) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(NavRoutes.DASHBOARD) {
                            popUpTo(NavRoutes.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            // Main Screens
            composable(NavRoutes.DASHBOARD) {
                DashboardScreen(
                    onNavigateToTasks = { navController.navigate(NavRoutes.TASKS) },
                    onNavigateToTimeTracking = { navController.navigate(NavRoutes.TIME_TRACKING) },
                    onNavigateToQueries = { navController.navigate(NavRoutes.QUERIES) },
                    onNavigateToReports = { navController.navigate(NavRoutes.REPORTS) }
                )
            }

            composable(NavRoutes.TASKS) {
                TaskListScreen(
                    onTaskClick = { taskId -> navController.navigate(NavRoutes.taskDetails(taskId)) },
                    onCreateTask = { navController.navigate(NavRoutes.CREATE_TASK) }
                )
            }

            composable(NavRoutes.CREATE_TASK) {
                CreateTaskScreen(
                    onTaskCreated = {
                        navController.popBackStack()
                    }
                )
            }

            composable(
                route = NavRoutes.TASK_DETAILS,
                arguments = listOf(
                    navArgument("taskId") { type = androidx.navigation.NavType.StringType }
                )
            ) { backStackEntry ->
                val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
                TaskDetailsScreen(
                    taskId = taskId,
                    onEditTask = { navController.navigate(NavRoutes.editTask(taskId)) },
                    onNavigateToQueries = { navController.navigate(NavRoutes.QUERIES) }
                )
            }

            composable(NavRoutes.TIME_TRACKING) {
                TimeTrackingScreen(
                    onNavigateToTimer = { navController.navigate(NavRoutes.TIMER) }
                )
            }

            composable(NavRoutes.TIMER) {
                TimerScreen(
                    onBackPressed = { navController.popBackStack() }
                )
            }

            composable(NavRoutes.QUERIES) {
                QueryListScreen(
                    onCreateQuery = { taskId -> navController.navigate(NavRoutes.createQuery(taskId)) },
                    onQueryClick = { queryId -> navController.navigate(NavRoutes.queryDetails(queryId)) }
                )
            }

            composable(
                route = NavRoutes.CREATE_QUERY,
                arguments = listOf(
                    navArgument("taskId") { type = androidx.navigation.NavType.StringType }
                )
            ) { backStackEntry ->
                val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
                CreateQueryScreen(
                    taskId = taskId,
                    onQueryCreated = {
                        navController.popBackStack()
                    }
                )
            }

            composable(NavRoutes.REPORTS) {
                ReportsScreen(
                    onNavigateToAttendanceReport = { navController.navigate(NavRoutes.ATTENDANCE_REPORT) },
                    onNavigateToBreakLogsReport = { navController.navigate(NavRoutes.BREAK_LOGS_REPORT) }
                )
            }

            composable(NavRoutes.PROFILE) {
                ProfileScreen(
                    onNavigateToSettings = { navController.navigate(NavRoutes.SETTINGS) }
                )
            }

            // Additional screens can be added here as needed
        }
    }
}
