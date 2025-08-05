package com.propvivo.app.domain.repository

import com.propvivo.app.domain.model.Query
import com.propvivo.app.domain.model.QueryStatus
import kotlinx.coroutines.flow.Flow
import java.io.File

interface QueryRepository {
    fun getQueries(): Flow<List<Query>>
    fun getQueryById(queryId: String): Flow<Query?>
    fun getQueriesByTask(taskId: String): Flow<List<Query>>
    fun getQueriesByUser(userId: String): Flow<List<Query>>
    suspend fun createQuery(
        taskId: String,
        subject: String,
        description: String,
        attachments: List<File>
    ): Result<Query>
    suspend fun updateQueryStatus(queryId: String, status: QueryStatus): Result<Query>
    suspend fun addResponse(queryId: String, response: String): Result<Query>
    suspend fun deleteQuery(queryId: String): Result<Unit>
}
