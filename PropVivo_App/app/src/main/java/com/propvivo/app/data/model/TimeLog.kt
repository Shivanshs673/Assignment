package com.propvivo.app.data.model

import com.google.gson.annotations.SerializedName

data class TimeLog(
    @SerializedName("id")
    val id: String,
    @SerializedName("userId")
    val userId: String?,
    @SerializedName("userName")
    val userName: String?,
    @SerializedName("taskId")
    val taskId: String?,
    @SerializedName("taskTitle")
    val taskTitle: String?,
    @SerializedName("date")
    val date: String,
    @SerializedName("startTime")
    val startTime: String?,
    @SerializedName("endTime")
    val endTime: String?,
    @SerializedName("pauseStartTime")
    val pauseStartTime: String?,
    @SerializedName("pauseEndTime")
    val pauseEndTime: String?,
    @SerializedName("totalHours")
    val totalHours: Double,
    @SerializedName("breakHours")
    val breakHours: Double,
    @SerializedName("workHours")
    val workHours: Double,
    @SerializedName("status")
    val status: TimeLogStatus,
    @SerializedName("type")
    val type: TimeLogType,
    @SerializedName("notes")
    val notes: String?,
    @SerializedName("isEightHourCompliant")
    val isEightHourCompliant: Boolean
)

enum class TimeLogStatus {
    @SerializedName("Active")
    ACTIVE,
    @SerializedName("Paused")
    PAUSED,
    @SerializedName("Completed")
    COMPLETED
}

enum class TimeLogType {
    @SerializedName("Work")
    WORK,
    @SerializedName("Break")
    BREAK
} 