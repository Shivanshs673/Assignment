package com.propvivo.app.ui.state

import com.propvivo.app.data.model.Query

data class QueryUiState(
    val queries: List<Query> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)