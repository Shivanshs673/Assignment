package com.propvivo.app.domain.model

import java.time.Instant

enum class TimeLogType {
    WORK,
    BREAK,
    LUNCH
}

enum class TimeLogStatus {
    ACTIVE,
    PAUSED,
    COMPLETED
}

data class TimeLog(
    val id: String,
    val taskId: String,
    val userId: String,
    val startTime: Instant,
    val endTime: Instant? = null,
    val type: TimeLogType,
    val status: TimeLogStatus,
    val totalDuration: Long = 0 // Duration in minutes
)
