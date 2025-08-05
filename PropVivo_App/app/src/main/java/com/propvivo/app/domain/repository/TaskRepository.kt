package com.propvivo.app.domain.repository

import com.propvivo.app.data.model.Task
import com.propvivo.app.data.model.TaskPriority
import com.propvivo.app.data.model.TaskStatus
import com.propvivo.app.data.remote.CreateTaskRequest
import com.propvivo.app.data.remote.UpdateTaskRequest
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    suspend fun getTasks(
        pageNumber: Int = 1,
        pageSize: Int = 20,
        assignedToUserId: String? = null,
        status: TaskStatus? = null,
        priority: TaskPriority? = null
    ): Result<List<Task>>
    
    suspend fun getAssignedTasks(pageNumber: Int = 1, pageSize: Int = 20): Result<List<Task>>
    
    suspend fun createTask(request: CreateTaskRequest): Result<String>
    
    suspend fun updateTask(taskId: String, request: UpdateTaskRequest): Result<String>
    
    suspend fun deleteTask(taskId: String): Result<String>
    
    suspend fun getTaskById(taskId: String): Result<Task>
    
    fun getTasksFlow(): Flow<List<Task>>
}
