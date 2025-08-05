package com.propvivo.app.data.repository

import com.propvivo.app.data.model.Query
import com.propvivo.app.data.remote.ApiService
import javax.inject.Inject

class QueryRepository @Inject constructor(private val apiService: ApiService) {

    suspend fun getQueries(): List<Query> {
        return apiService.getTaskQueries().data
    }
}