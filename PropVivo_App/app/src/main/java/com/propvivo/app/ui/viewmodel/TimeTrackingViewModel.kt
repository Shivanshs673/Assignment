package com.propvivo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.propvivo.app.data.model.TimeLog
import com.propvivo.app.data.remote.StartTimerRequest
import com.propvivo.app.data.remote.StopTimerRequest
import com.propvivo.app.data.remote.PauseTimerRequest
import com.propvivo.app.data.remote.ResumeTimerRequest
import com.propvivo.app.domain.repository.TimeTrackingRepository
import com.propvivo.app.ui.state.TimeTrackingUiState
import com.propvivo.app.ui.state.TimerState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TimeTrackingViewModel @Inject constructor(
    private val timeTrackingRepository: TimeTrackingRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TimeTrackingUiState())
    val uiState: StateFlow<TimeTrackingUiState> = _uiState.asStateFlow()

    private val _timerState = MutableStateFlow(TimerState())
    val timerState: StateFlow<TimerState> = _timerState.asStateFlow()

    private var currentUserId: String? = null

    fun initialize(userId: String) {
        currentUserId = userId
        loadTimeTrackingData()
    }

    private fun loadTimeTrackingData() {
        viewModelScope.launch {
            currentUserId?.let { userId ->
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                try {
                    // Load active time log
                    val activeLogResult = timeTrackingRepository.getActiveTimeLog(userId)
                    activeLogResult.fold(
                        onSuccess = { activeLog ->
                            _uiState.value = _uiState.value.copy(
                                activeTimeLog = activeLog,
                                isTimerRunning = activeLog?.status == com.propvivo.app.data.model.TimeLogStatus.ACTIVE,
                                isPaused = activeLog?.status == com.propvivo.app.data.model.TimeLogStatus.PAUSED
                            )
                            
                            // Update timer state
                            activeLog?.let { log ->
                                _timerState.value = _timerState.value.copy(
                                    isRunning = log.status == com.propvivo.app.data.model.TimeLogStatus.ACTIVE,
                                    isPaused = log.status == com.propvivo.app.data.model.TimeLogStatus.PAUSED,
                                    currentTaskId = log.taskId,
                                    currentTaskTitle = log.taskTitle
                                )
                            }
                        },
                        onFailure = { exception ->
                            _uiState.value = _uiState.value.copy(
                                error = exception.message ?: "Failed to load active time log"
                            )
                        }
                    )
                    
                    // Load today's work hours
                    val workHoursResult = timeTrackingRepository.getTodayWorkHours(userId)
                    workHoursResult.fold(
                        onSuccess = { workHours ->
                            _uiState.value = _uiState.value.copy(todayWorkHours = workHours)
                        },
                        onFailure = { exception ->
                            _uiState.value = _uiState.value.copy(
                                error = exception.message ?: "Failed to load work hours"
                            )
                        }
                    )
                    
                    // Check compliance
                    val complianceResult = timeTrackingRepository.isEightHourCompliant(userId)
                    complianceResult.fold(
                        onSuccess = { isCompliant ->
                            _uiState.value = _uiState.value.copy(isEightHourCompliant = isCompliant)
                        },
                        onFailure = { exception ->
                            _uiState.value = _uiState.value.copy(
                                error = exception.message ?: "Failed to check compliance"
                            )
                        }
                    )
                    
                    _uiState.value = _uiState.value.copy(isLoading = false)
                } catch (e: Exception) {
                    _uiState.value = _uiState.value.copy(
                        error = e.message ?: "Unknown error occurred",
                        isLoading = false
                    )
                }
            }
        }
    }

    fun startTimer(taskId: String, taskTitle: String) {
        viewModelScope.launch {
            currentUserId?.let { userId ->
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                try {
                    val request = StartTimerRequest(taskId, userId)
                    val result = timeTrackingRepository.startTimer(request)
                    
                    result.fold(
                        onSuccess = { timeLogId ->
                            _uiState.value = _uiState.value.copy(
                                isTimerRunning = true,
                                isPaused = false,
                                isLoading = false
                            )
                            
                            _timerState.value = _timerState.value.copy(
                                isRunning = true,
                                isPaused = false,
                                startTime = System.currentTimeMillis(),
                                currentTaskId = taskId,
                                currentTaskTitle = taskTitle
                            )
                        },
                        onFailure = { exception ->
                            _uiState.value = _uiState.value.copy(
                                error = exception.message ?: "Failed to start timer",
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
    }

    fun stopTimer() {
        viewModelScope.launch {
            val activeLog = _uiState.value.activeTimeLog
            if (activeLog != null) {
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                try {
                    val request = StopTimerRequest(activeLog.id, activeLog.userId ?: "")
                    val result = timeTrackingRepository.stopTimer(request)
                    
                    result.fold(
                        onSuccess = { totalHours ->
                            _uiState.value = _uiState.value.copy(
                                isTimerRunning = false,
                                isPaused = false,
                                activeTimeLog = null,
                                todayWorkHours = _uiState.value.todayWorkHours + totalHours,
                                isLoading = false
                            )
                            
                            _timerState.value = TimerState()
                        },
                        onFailure = { exception ->
                            _uiState.value = _uiState.value.copy(
                                error = exception.message ?: "Failed to stop timer",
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
    }

    fun pauseTimer() {
        viewModelScope.launch {
            val activeLog = _uiState.value.activeTimeLog
            if (activeLog != null) {
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                try {
                    val request = PauseTimerRequest(activeLog.id, activeLog.userId ?: "")
                    val result = timeTrackingRepository.pauseTimer(request)
                    
                    result.fold(
                        onSuccess = {
                            _uiState.value = _uiState.value.copy(
                                isTimerRunning = false,
                                isPaused = true,
                                isLoading = false
                            )
                            
                            _timerState.value = _timerState.value.copy(
                                isRunning = false,
                                isPaused = true,
                                pauseStartTime = System.currentTimeMillis()
                            )
                        },
                        onFailure = { exception ->
                            _uiState.value = _uiState.value.copy(
                                error = exception.message ?: "Failed to pause timer",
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
    }

    fun resumeTimer() {
        viewModelScope.launch {
            val activeLog = _uiState.value.activeTimeLog
            if (activeLog != null) {
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                try {
                    val request = ResumeTimerRequest(activeLog.id, activeLog.userId ?: "")
                    val result = timeTrackingRepository.resumeTimer(request)
                    
                    result.fold(
                        onSuccess = {
                            _uiState.value = _uiState.value.copy(
                                isTimerRunning = true,
                                isPaused = false,
                                isLoading = false
                            )
                            
                            val currentTimer = _timerState.value
                            val pauseDuration = System.currentTimeMillis() - currentTimer.pauseStartTime
                            _timerState.value = currentTimer.copy(
                                isRunning = true,
                                isPaused = false,
                                totalPausedTime = currentTimer.totalPausedTime + pauseDuration
                            )
                        },
                        onFailure = { exception ->
                            _uiState.value = _uiState.value.copy(
                                error = exception.message ?: "Failed to resume timer",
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
    }

    fun refresh() {
        loadTimeTrackingData()
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
} 