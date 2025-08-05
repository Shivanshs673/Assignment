package com.propvivo.app.data.remote

import com.propvivo.app.data.model.*
import okhttp3.MultipartBody
import retrofit2.http.*

interface ApiService {
    
    // Authentication
    @POST("api/v1.0/auth/login")
    suspend fun login(@Body request: LoginRequest): ApiResponse<LoginResponse>
    
    // Tasks
    @GET("api/v1.0/task")
    suspend fun getTasks(
        @Query("pageNumber") pageNumber: Int = 1,
        @Query("pageSize") pageSize: Int = 20,
        @Query("assignedToUserId") assignedToUserId: String? = null,
        @Query("status") status: String? = null,
        @Query("priority") priority: String? = null
    ): PaginatedResponse<Task>
    
    @GET("api/v1.0/task/assigned")
    suspend fun getAssignedTasks(
        @Query("pageNumber") pageNumber: Int = 1,
        @Query("pageSize") pageSize: Int = 20
    ): PaginatedResponse<Task>
    
    @POST("api/v1.0/task")
    suspend fun createTask(@Body request: CreateTaskRequest): ApiResponse<CreateTaskResponse>
    
    @PUT("api/v1.0/task/{taskId}")
    suspend fun updateTask(
        @Path("taskId") taskId: String,
        @Body request: UpdateTaskRequest
    ): ApiResponse<UpdateTaskResponse>
    
    @DELETE("api/v1.0/task/{taskId}")
    suspend fun deleteTask(@Path("taskId") taskId: String): ApiResponse<DeleteTaskResponse>
    
    // Time Tracking
    @GET("api/v1.0/timelog")
    suspend fun getTimeLogs(
        @Query("pageNumber") pageNumber: Int = 1,
        @Query("pageSize") pageSize: Int = 20,
        @Query("userId") userId: String? = null,
        @Query("date") date: String? = null
    ): PaginatedResponse<TimeLog>
    
    @POST("api/v1.0/timelog/start")
    suspend fun startTimer(@Body request: StartTimerRequest): ApiResponse<StartTimerResponse>
    
    @POST("api/v1.0/timelog/stop")
    suspend fun stopTimer(@Body request: StopTimerRequest): ApiResponse<StopTimerResponse>
    
    @POST("api/v1.0/timelog/pause")
    suspend fun pauseTimer(@Body request: PauseTimerRequest): ApiResponse<PauseTimerResponse>
    
    @POST("api/v1.0/timelog/resume")
    suspend fun resumeTimer(@Body request: ResumeTimerRequest): ApiResponse<ResumeTimerResponse>
    
    // Task Queries
    @GET("api/v1.0/query")
    suspend fun getTaskQueries(
        @Query("pageNumber") pageNumber: Int = 1,
        @Query("pageSize") pageSize: Int = 20,
        @Query("taskId") taskId: String? = null,
        @Query("userId") userId: String? = null,
        @Query("status") status: String? = null
    ): PaginatedResponse<TaskQuery>
    
    @POST("api/v1.0/query")
    suspend fun createTaskQuery(@Body request: CreateQueryRequest): ApiResponse<CreateQueryResponse>
    
    @PUT("api/v1.0/query/{queryId}")
    suspend fun updateTaskQuery(
        @Path("queryId") queryId: String,
        @Body request: UpdateQueryRequest
    ): ApiResponse<UpdateQueryResponse>
    
    @DELETE("api/v1.0/query/{queryId}")
    suspend fun deleteTaskQuery(@Path("queryId") queryId: String): ApiResponse<DeleteQueryResponse>
    
    // Dashboard
    @GET("api/v1.0/dashboard/employee")
    suspend fun getEmployeeDashboard(
        @Query("userId") userId: String? = null,
        @Query("date") date: String? = null
    ): ApiResponse<EmployeeDashboardResponse>
    
    @GET("api/v1.0/dashboard/superior")
    suspend fun getSuperiorDashboard(
        @Query("userId") userId: String? = null,
        @Query("date") date: String? = null
    ): ApiResponse<SuperiorDashboardResponse>
    
    // Reports
    @GET("api/v1.0/report/attendance")
    suspend fun getAttendanceReport(
        @Query("userId") userId: String? = null,
        @Query("startDate") startDate: String? = null,
        @Query("endDate") endDate: String? = null
    ): ApiResponse<AttendanceReportResponse>
    
    @GET("api/v1.0/report/breaklogs")
    suspend fun getBreakLogsReport(
        @Query("userId") userId: String? = null,
        @Query("startDate") startDate: String? = null,
        @Query("endDate") endDate: String? = null
    ): ApiResponse<BreakLogsReportResponse>
    
    // Media Upload
    @Multipart
    @POST("api/v1.0/media/upload")
    suspend fun uploadMedia(
        @Part file: MultipartBody.Part,
        @Part("folderName") folderName: String
    ): ApiResponse<BlobResponseDto>
    
    // Health Check
    @GET("api/v1.0/health")
    suspend fun healthCheck(): ApiResponse<String>
}

// Request/Response models for API calls
data class CreateTaskRequest(
    val title: String,
    val description: String?,
    val assignedToUserId: String?,
    val dueDate: String?,
    val estimatedHours: Double,
    val priority: TaskPriority,
    val isSelfAdded: Boolean = false,
    val category: String?,
    val tags: List<String>?
)

data class CreateTaskResponse(
    val taskId: String,
    val message: String
)

data class UpdateTaskRequest(
    val taskId: String,
    val title: String?,
    val description: String?,
    val status: TaskStatus?,
    val priority: TaskPriority?,
    val estimatedHours: Double?,
    val actualHours: Double?,
    val dueDate: String?,
    val userId: String?
)

data class UpdateTaskResponse(
    val taskId: String,
    val message: String
)

data class DeleteTaskResponse(
    val taskId: String,
    val message: String
)

data class StartTimerRequest(
    val taskId: String,
    val userId: String
)

data class StartTimerResponse(
    val timeLogId: String,
    val startTime: String,
    val message: String
)

data class StopTimerRequest(
    val timeLogId: String,
    val userId: String
)

data class StopTimerResponse(
    val timeLogId: String,
    val endTime: String,
    val totalHours: Double,
    val message: String
)

data class PauseTimerRequest(
    val timeLogId: String,
    val userId: String
)

data class PauseTimerResponse(
    val timeLogId: String,
    val pauseStartTime: String,
    val message: String
)

data class ResumeTimerRequest(
    val timeLogId: String,
    val userId: String
)

data class ResumeTimerResponse(
    val timeLogId: String,
    val pauseEndTime: String,
    val message: String
)

data class CreateQueryRequest(
    val taskId: String,
    val subject: String,
    val description: String,
    val priority: QueryPriority,
    val attachments: List<String>?
)

data class CreateQueryResponse(
    val queryId: String,
    val message: String
)

data class UpdateQueryRequest(
    val queryId: String,
    val status: QueryStatus?,
    val response: String?
)

data class UpdateQueryResponse(
    val queryId: String,
    val message: String
)

data class DeleteQueryResponse(
    val queryId: String,
    val message: String
)

data class EmployeeDashboardResponse(
    val assignedTasks: List<Task>,
    val activeTimeLog: TimeLog?,
    val todayWorkHours: Double,
    val isEightHourCompliant: Boolean,
    val recentQueries: List<TaskQuery>
)

data class SuperiorDashboardResponse(
    val employeeTasks: List<Task>,
    val pendingQueries: List<TaskQuery>,
    val totalEmployees: Int,
    val activeEmployees: Int
)

data class AttendanceReportResponse(
    val timeLogs: List<TimeLog>,
    val totalWorkHours: Double,
    val totalBreakHours: Double,
    val complianceStatus: String
)

data class BreakLogsReportResponse(
    val breakLogs: List<TimeLog>,
    val totalBreakHours: Double,
    val averageBreakDuration: Double
)

data class BlobResponseDto(
    val status: String,
    val error: Boolean,
    val blob: BlobDto
)

data class BlobDto(
    val name: String,
    val uri: String,
    val path: String
) 