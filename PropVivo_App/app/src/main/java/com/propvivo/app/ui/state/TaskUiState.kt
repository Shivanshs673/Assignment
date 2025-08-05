package com.propvivo.app.ui.state

import com.propvivo.app.data.model.Task
import com.propvivo.app.data.model.TaskPriority
import com.propvivo.app.data.model.TaskStatus

data class TaskUiState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedTask: Task? = null,
    val isRefreshing: Boolean = false
)

data class TaskFormState(
    val title: String = "",
    val description: String = "",
    val estimatedHours: String = "",
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val dueDate: String = "",
    val category: String = "",
    val tags: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

data class TaskFilterState(
    val status: TaskStatus? = null,
    val priority: TaskPriority? = null,
    val searchQuery: String = ""
) 