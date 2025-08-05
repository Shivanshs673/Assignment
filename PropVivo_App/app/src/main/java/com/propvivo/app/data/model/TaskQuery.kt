package com.propvivo.app.data.model

import com.google.gson.annotations.SerializedName

data class TaskQuery(
    @SerializedName("id")
    val id: String,
    @SerializedName("taskId")
    val taskId: String?,
    @SerializedName("taskTitle")
    val taskTitle: String?,
    @SerializedName("userId")
    val userId: String?,
    @SerializedName("userName")
    val userName: String?,
    @SerializedName("subject")
    val subject: String?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("priority")
    val priority: QueryPriority,
    @SerializedName("status")
    val status: QueryStatus,
    @SerializedName("createdDate")
    val createdDate: String?,
    @SerializedName("resolvedDate")
    val resolvedDate: String?,
    @SerializedName("resolvedByUserId")
    val resolvedByUserId: String?,
    @SerializedName("resolvedByUserName")
    val resolvedByUserName: String?,
    @SerializedName("response")
    val response: String?,
    @SerializedName("attachments")
    val attachments: List<String>?
)

enum class QueryPriority {
    @SerializedName("Low")
    LOW,
    @SerializedName("Medium")
    MEDIUM,
    @SerializedName("High")
    HIGH
}

enum class QueryStatus {
    @SerializedName("Open")
    OPEN,
    @SerializedName("InProgress")
    IN_PROGRESS,
    @SerializedName("Resolved")
    RESOLVED
} 