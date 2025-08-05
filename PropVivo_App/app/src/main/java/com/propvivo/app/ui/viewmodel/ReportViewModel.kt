package com.propvivo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.propvivo.app.data.repository.ReportRepository
import com.propvivo.app.ui.state.ReportUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportViewModel @Inject constructor(
    private val reportRepository: ReportRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReportUiState())
    val uiState: StateFlow<ReportUiState> = _uiState

    fun loadAttendanceReport() {
        viewModelScope.launch {
            _uiState.value = ReportUiState(isLoading = true)
            try {
                val report = reportRepository.getAttendanceReport()
                _uiState.value = ReportUiState(attendanceReport = report)
            } catch (e: Exception) {
                _uiState.value = ReportUiState(error = e.message)
            }
        }
    }
}