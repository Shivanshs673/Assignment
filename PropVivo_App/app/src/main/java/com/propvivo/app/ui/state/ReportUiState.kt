package com.propvivo.app.ui.state

import com.propvivo.app.data.model.AttendanceReportResponse

data class ReportUiState(
    val attendanceReport: AttendanceReportResponse? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)