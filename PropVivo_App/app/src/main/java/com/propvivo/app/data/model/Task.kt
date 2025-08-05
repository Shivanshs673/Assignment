package com.propvivo.app.data.model

import com.google.gson.annotations.SerializedName

data class Task(
    @SerializedName("id")
    val id: String,
    @SerializedName("title")
    val title: String?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("assignedToUserId")
    val assignedToUserId: String?,
    @SerializedName("assignedToUserName")
    val assignedToUserName: String?,
    @SerializedName("assignedByUserId")
    val assignedByUserId: String?,
    @SerializedName("assignedByUserName")
    val assignedByUserName: String?,
    @SerializedName("assignedDate")
    val assignedDate: String?,
    @SerializedName("dueDate")
    val dueDate: String?,
    @SerializedName("estimatedHours")
    val estimatedHours: Double,
    @SerializedName("actualHours")
    val actualHours: Double,
    @SerializedName("status")
    val status: TaskStatus,
    @SerializedName("priority")
    val priority: TaskPriority,
    @SerializedName("isSelfAdded")
    val isSelfAdded: Boolean,
    @SerializedName("projectId")
    val projectId: String?,
    @SerializedName("projectName")
    val projectName: String?,
    @SerializedName("category")
    val category: String?,
    @SerializedName("tags")
    val tags: List<String>?
)

enum class TaskStatus {
    @SerializedName("Assigned")
    ASSIGNED,
    @SerializedName("InProgress")
    IN_PROGRESS,
    @SerializedName("Completed")
    COMPLETED,
    @SerializedName("OnHold")
    ON_HOLD
}

enum class TaskPriority {
    @SerializedName("Low")
    LOW,
    @SerializedName("Medium")
    MEDIUM,
    @SerializedName("High")
    HIGH,
    @SerializedName("Critical")
    CRITICAL
} 