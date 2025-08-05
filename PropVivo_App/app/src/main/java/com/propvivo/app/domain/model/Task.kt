package com.propvivo.app.domain.model

import java.time.Instant

enum class TaskStatus {
    TODO,
    IN_PROGRESS,
    COMPLETED,
    ON_HOLD
}

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val estimatedHours: Float,
    val actualHours: Float = 0f,
    val status: TaskStatus,
    val assignedTo: String,
    val createdBy: String,
    val createdAt: Instant,
    val isActive: Boolean = false,
    val dueDate: Instant? = null
)
