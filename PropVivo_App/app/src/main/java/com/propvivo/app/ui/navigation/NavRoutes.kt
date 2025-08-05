package com.propvivo.app.ui.navigation

object NavRoutes {
    // Authentication
    const val LOGIN = "login"
    
    // Main Navigation
    const val DASHBOARD = "dashboard"
    const val TASKS = "tasks"
    const val TIME_TRACKING = "time_tracking"
    const val QUERIES = "queries"
    const val REPORTS = "reports"
    const val PROFILE = "profile"
    
    // Task Management
    const val TASK_DETAILS = "task_details/{taskId}"
    const val CREATE_TASK = "create_task"
    const val EDIT_TASK = "edit_task/{taskId}"
    
    // Time Tracking
    const val TIMER = "timer"
    const val TIME_LOG_DETAILS = "time_log_details/{timeLogId}"
    
    // Queries
    const val CREATE_QUERY = "create_query/{taskId}"
    const val QUERY_DETAILS = "query_details/{queryId}"
    
    // Reports
    const val ATTENDANCE_REPORT = "attendance_report"
    const val BREAK_LOGS_REPORT = "break_logs_report"
    
    // Settings
    const val SETTINGS = "settings"
    
    // Helper functions for routes with parameters
    fun taskDetails(taskId: String) = "task_details/$taskId"
    fun editTask(taskId: String) = "edit_task/$taskId"
    fun timeLogDetails(timeLogId: String) = "time_log_details/$timeLogId"
    fun createQuery(taskId: String) = "create_query/$taskId"
    fun queryDetails(queryId: String) = "query_details/$queryId"
} 