package com.propvivo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.propvivo.app.data.model.Task
import com.propvivo.app.data.model.TaskPriority
import com.propvivo.app.data.model.TaskStatus
import com.propvivo.app.data.remote.CreateTaskRequest
import com.propvivo.app.data.remote.UpdateTaskRequest
import com.propvivo.app.domain.repository.TaskRepository
import com.propvivo.app.ui.state.TaskFilterState
import com.propvivo.app.ui.state.TaskFormState
import com.propvivo.app.ui.state.TaskUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val taskRepository: TaskRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    private val _formState = MutableStateFlow(TaskFormState())
    val formState: StateFlow<TaskFormState> = _formState.asStateFlow()

    private val _filterState = MutableStateFlow(TaskFilterState())
    val filterState: StateFlow<TaskFilterState> = _filterState.asStateFlow()

    init {
        loadTasks()
    }

    fun loadTasks() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val filter = _filterState.value
                val result = taskRepository.getTasks(
                    assignedToUserId = null,
                    status = filter.status,
                    priority = filter.priority
                )
                
                result.fold(
                    onSuccess = { tasks ->
                        val filteredTasks = if (filter.searchQuery.isNotEmpty()) {
                            tasks.filter { task ->
                                task.title?.contains(filter.searchQuery, ignoreCase = true) == true ||
                                task.description?.contains(filter.searchQuery, ignoreCase = true) == true
                            }
                        } else {
                            tasks
                        }
                        
                        _uiState.value = _uiState.value.copy(
                            tasks = filteredTasks,
                            isLoading = false
                        )
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            error = exception.message ?: "Failed to load tasks",
                            isLoading = false
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Unknown error occurred",
                    isLoading = false
                )
            }
        }
    }

    fun loadAssignedTasks() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val result = taskRepository.getAssignedTasks()
                result.fold(
                    onSuccess = { tasks ->
                        _uiState.value = _uiState.value.copy(
                            tasks = tasks,
                            isLoading = false
                        )
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            error = exception.message ?: "Failed to load assigned tasks",
                            isLoading = false
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Unknown error occurred",
                    isLoading = false
                )
            }
        }
    }

    fun createTask() {
        viewModelScope.launch {
            val form = _formState.value
            if (form.title.isBlank()) {
                _formState.value = form.copy(error = "Title is required")
                return@launch
            }

            _formState.value = form.copy(isLoading = true, error = null)
            
            try {
                val request = CreateTaskRequest(
                    title = form.title,
                    description = form.description.takeIf { it.isNotBlank() },
                    assignedToUserId = null, // Will be set by backend
                    dueDate = form.dueDate.takeIf { it.isNotBlank() },
                    estimatedHours = form.estimatedHours.toDoubleOrNull() ?: 0.0,
                    priority = form.priority,
                    isSelfAdded = true,
                    category = form.category.takeIf { it.isNotBlank() },
                    tags = form.tags.takeIf { it.isNotEmpty() }
                )
                
                val result = taskRepository.createTask(request)
                result.fold(
                    onSuccess = {
                        _formState.value = TaskFormState()
                        loadTasks()
                    },
                    onFailure = { exception ->
                        _formState.value = form.copy(
                            error = exception.message ?: "Failed to create task",
                            isLoading = false
                        )
                    }
                )
            } catch (e: Exception) {
                _formState.value = form.copy(
                    error = e.message ?: "Unknown error occurred",
                    isLoading = false
                )
            }
        }
    }

    fun updateTask(taskId: String, status: TaskStatus? = null, priority: TaskPriority? = null) {
        viewModelScope.launch {
            try {
                val request = UpdateTaskRequest(
                    taskId = taskId,
                    title = null,
                    description = null,
                    status = status,
                    priority = priority,
                    estimatedHours = null,
                    actualHours = null,
                    dueDate = null,
                    userId = null // Will be set by backend
                )
                
                val result = taskRepository.updateTask(taskId, request)
                result.fold(
                    onSuccess = {
                        loadTasks()
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            error = exception.message ?: "Failed to update task"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            try {
                val result = taskRepository.deleteTask(taskId)
                result.fold(
                    onSuccess = {
                        loadTasks()
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            error = exception.message ?: "Failed to delete task"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }

    fun selectTask(task: Task) {
        _uiState.value = _uiState.value.copy(selectedTask = task)
    }

    fun clearSelectedTask() {
        _uiState.value = _uiState.value.copy(selectedTask = null)
    }

    fun updateFilter(filter: TaskFilterState) {
        _filterState.value = filter
        loadTasks()
    }

    fun updateFormState(form: TaskFormState) {
        _formState.value = form
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
        _formState.value = _formState.value.copy(error = null)
    }

    fun refresh() {
        _uiState.value = _uiState.value.copy(isRefreshing = true)
        loadTasks()
        _uiState.value = _uiState.value.copy(isRefreshing = false)
    }
} 