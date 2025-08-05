package com.propvivo.app.ui.state

import com.propvivo.app.data.model.TimeLog
import com.propvivo.app.data.model.TimeLogStatus

data class TimeTrackingUiState(
    val activeTimeLog: TimeLog? = null,
    val todayWorkHours: Double = 0.0,
    val isEightHourCompliant: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isTimerRunning: Boolean = false,
    val isPaused: Boolean = false
)

data class TimerState(
    val isRunning: Boolean = false,
    val isPaused: Boolean = false,
    val startTime: Long = 0L,
    val pauseStartTime: Long = 0L,
    val totalPausedTime: Long = 0L,
    val currentTaskId: String? = null,
    val currentTaskTitle: String? = null
) 