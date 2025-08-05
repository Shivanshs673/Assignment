package com.propvivo.app.data.repository

import com.propvivo.app.data.model.AttendanceReportResponse
import com.propvivo.app.data.remote.ApiService
import javax.inject.Inject

class ReportRepository @Inject constructor(private val apiService: ApiService) {

    suspend fun getAttendanceReport(): AttendanceReportResponse {
        return apiService.getAttendanceReport().data
    }
}