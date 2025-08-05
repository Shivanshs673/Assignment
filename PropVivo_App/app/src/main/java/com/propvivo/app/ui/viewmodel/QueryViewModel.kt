package com.propvivo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.propvivo.app.data.repository.QueryRepository
import com.propvivo.app.ui.state.QueryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QueryViewModel @Inject constructor(
    private val queryRepository: QueryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QueryUiState())
    val uiState: StateFlow<QueryUiState> = _uiState

    fun loadQueries() {
        viewModelScope.launch {
            _uiState.value = QueryUiState(isLoading = true)
            try {
                val queries = queryRepository.getQueries()
                _uiState.value = QueryUiState(queries = queries)
            } catch (e: Exception) {
                _uiState.value = QueryUiState(error = e.message)
            }
        }
    }
}