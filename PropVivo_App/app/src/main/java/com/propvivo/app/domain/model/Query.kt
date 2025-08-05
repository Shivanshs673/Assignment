package com.propvivo.app.domain.model

import java.time.Instant

enum class QueryStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED
}

data class Query(
    val id: String,
    val taskId: String,
    val subject: String,
    val description: String,
    val attachments: List<Attachment>,
    val status: QueryStatus,
    val raisedBy: String,
    val raisedAt: Instant,
    val responses: List<QueryResponse> = emptyList()
)

data class Attachment(
    val id: String,
    val name: String,
    val url: String,
    val type: String,
    val size: Long
)

data class QueryResponse(
    val id: String,
    val queryId: String,
    val response: String,
    val respondedBy: String,
    val respondedAt: Instant
)
