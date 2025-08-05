package com.propvivo.app.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object EmployeeDashboard : Screen("employee_dashboard")
    object SuperiorDashboard : Screen("superior_dashboard")
    object TaskDetail : Screen("task/{taskId}") {
        fun createRoute(taskId: String) = "task/$taskId"
    }
    object CreateTask : Screen("create_task")
    object CreateQuery : Screen("create_query")
    object QueryList : Screen("queries")
    object Reports : Screen("reports")
}
