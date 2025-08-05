package com.propvivo.app.data.repository

import com.propvivo.app.data.model.Task
import com.propvivo.app.data.model.TaskPriority
import com.propvivo.app.data.model.TaskStatus
import com.propvivo.app.data.remote.ApiService
import com.propvivo.app.data.remote.CreateTaskRequest
import com.propvivo.app.data.remote.UpdateTaskRequest
import com.propvivo.app.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : TaskRepository {

    private val _tasksFlow = MutableStateFlow<List<Task>>(emptyList())

    override suspend fun getTasks(
        pageNumber: Int,
        pageSize: Int,
        assignedToUserId: String?,
        status: TaskStatus?,
        priority: TaskPriority?
    ): Result<List<Task>> {
        return try {
            val response = apiService.getTasks(
                pageNumber = pageNumber,
                pageSize = pageSize,
                assignedToUserId = assignedToUserId,
                status = status?.name,
                priority = priority?.name
            )
            if (response.success && response.data != null) {
                _tasksFlow.value = response.data
                Result.success(response.data)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getAssignedTasks(pageNumber: Int, pageSize: Int): Result<List<Task>> {
        return try {
            val response = apiService.getAssignedTasks(pageNumber, pageSize)
            if (response.success && response.data != null) {
                _tasksFlow.value = response.data
                Result.success(response.data)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createTask(request: CreateTaskRequest): Result<String> {
        return try {
            val response = apiService.createTask(request)
            if (response.success && response.data != null) {
                Result.success(response.data.taskId)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateTask(taskId: String, request: UpdateTaskRequest): Result<String> {
        return try {
            val response = apiService.updateTask(taskId, request)
            if (response.success && response.data != null) {
                Result.success(response.data.taskId)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTask(taskId: String): Result<String> {
        return try {
            val response = apiService.deleteTask(taskId)
            if (response.success && response.data != null) {
                Result.success(response.data.taskId)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTaskById(taskId: String): Result<Task> {
        return try {
            val tasks = getTasks(1, 100).getOrThrow()
            val task = tasks.find { it.id == taskId }
            if (task != null) {
                Result.success(task)
            } else {
                Result.failure(Exception("Task not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getTasksFlow(): Flow<List<Task>> = _tasksFlow.asStateFlow()
} 