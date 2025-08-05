package com.propvivo.app.data.repository

import com.propvivo.app.data.model.TimeLog
import com.propvivo.app.data.remote.ApiService
import com.propvivo.app.data.remote.StartTimerRequest
import com.propvivo.app.data.remote.StopTimerRequest
import com.propvivo.app.data.remote.PauseTimerRequest
import com.propvivo.app.data.remote.ResumeTimerRequest
import com.propvivo.app.domain.repository.TimeTrackingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TimeTrackingRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : TimeTrackingRepository {

    private val _activeTimeLogFlow = MutableStateFlow<TimeLog?>(null)

    override suspend fun getTimeLogs(
        pageNumber: Int,
        pageSize: Int,
        userId: String?,
        date: String?
    ): Result<List<TimeLog>> {
        return try {
            val response = apiService.getTimeLogs(pageNumber, pageSize, userId, date)
            if (response.success && response.data != null) {
                Result.success(response.data)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun startTimer(request: StartTimerRequest): Result<String> {
        return try {
            val response = apiService.startTimer(request)
            if (response.success && response.data != null) {
                // Update active time log
                val activeTimeLog = TimeLog(
                    id = response.data.timeLogId,
                    userId = request.userId,
                    userName = null,
                    taskId = request.taskId,
                    taskTitle = null,
                    date = LocalDate.now().format(DateTimeFormatter.ISO_DATE),
                    startTime = response.data.startTime,
                    endTime = null,
                    pauseStartTime = null,
                    pauseEndTime = null,
                    totalHours = 0.0,
                    breakHours = 0.0,
                    workHours = 0.0,
                    status = com.propvivo.app.data.model.TimeLogStatus.ACTIVE,
                    type = com.propvivo.app.data.model.TimeLogType.WORK,
                    notes = null,
                    isEightHourCompliant = false
                )
                _activeTimeLogFlow.value = activeTimeLog
                Result.success(response.data.timeLogId)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun stopTimer(request: StopTimerRequest): Result<Double> {
        return try {
            val response = apiService.stopTimer(request)
            if (response.success && response.data != null) {
                _activeTimeLogFlow.value = null
                Result.success(response.data.totalHours)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun pauseTimer(request: PauseTimerRequest): Result<String> {
        return try {
            val response = apiService.pauseTimer(request)
            if (response.success && response.data != null) {
                // Update active time log status
                val currentLog = _activeTimeLogFlow.value
                if (currentLog != null) {
                    _activeTimeLogFlow.value = currentLog.copy(
                        status = com.propvivo.app.data.model.TimeLogStatus.PAUSED,
                        pauseStartTime = response.data.pauseStartTime
                    )
                }
                Result.success(response.data.timeLogId)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun resumeTimer(request: ResumeTimerRequest): Result<String> {
        return try {
            val response = apiService.resumeTimer(request)
            if (response.success && response.data != null) {
                // Update active time log status
                val currentLog = _activeTimeLogFlow.value
                if (currentLog != null) {
                    _activeTimeLogFlow.value = currentLog.copy(
                        status = com.propvivo.app.data.model.TimeLogStatus.ACTIVE,
                        pauseEndTime = response.data.pauseEndTime
                    )
                }
                Result.success(response.data.timeLogId)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getActiveTimeLog(userId: String): Result<TimeLog?> {
        return try {
            val today = LocalDate.now().format(DateTimeFormatter.ISO_DATE)
            val timeLogs = getTimeLogs(1, 100, userId, today).getOrThrow()
            val activeLog = timeLogs.find { 
                it.status == com.propvivo.app.data.model.TimeLogStatus.ACTIVE || 
                it.status == com.propvivo.app.data.model.TimeLogStatus.PAUSED 
            }
            _activeTimeLogFlow.value = activeLog
            Result.success(activeLog)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTodayWorkHours(userId: String): Result<Double> {
        return try {
            val today = LocalDate.now().format(DateTimeFormatter.ISO_DATE)
            val timeLogs = getTimeLogs(1, 100, userId, today).getOrThrow()
            val totalWorkHours = timeLogs.sumOf { it.workHours }
            Result.success(totalWorkHours)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun isEightHourCompliant(userId: String): Result<Boolean> {
        return try {
            val today = LocalDate.now().format(DateTimeFormatter.ISO_DATE)
            val timeLogs = getTimeLogs(1, 100, userId, today).getOrThrow()
            val isCompliant = timeLogs.any { it.isEightHourCompliant }
            Result.success(isCompliant)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getActiveTimeLogFlow(): Flow<TimeLog?> = _activeTimeLogFlow.asStateFlow()
} 