package com.propvivo.app.domain.repository

import com.propvivo.app.data.model.TimeLog
import com.propvivo.app.data.remote.StartTimerRequest
import com.propvivo.app.data.remote.StopTimerRequest
import com.propvivo.app.data.remote.PauseTimerRequest
import com.propvivo.app.data.remote.ResumeTimerRequest
import kotlinx.coroutines.flow.Flow

interface TimeTrackingRepository {
    suspend fun getTimeLogs(
        pageNumber: Int = 1,
        pageSize: Int = 20,
        userId: String? = null,
        date: String? = null
    ): Result<List<TimeLog>>
    
    suspend fun startTimer(request: StartTimerRequest): Result<String>
    
    suspend fun stopTimer(request: StopTimerRequest): Result<Double>
    
    suspend fun pauseTimer(request: PauseTimerRequest): Result<String>
    
    suspend fun resumeTimer(request: ResumeTimerRequest): Result<String>
    
    suspend fun getActiveTimeLog(userId: String): Result<TimeLog?>
    
    suspend fun getTodayWorkHours(userId: String): Result<Double>
    
    suspend fun isEightHourCompliant(userId: String): Result<Boolean>
    
    fun getActiveTimeLogFlow(): Flow<TimeLog?>
}
