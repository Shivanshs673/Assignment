package com.propvivo.app.ui.state

import com.propvivo.app.data.model.UserInfo

sealed class AuthUiState {
    object Initial : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val isLoggedIn: Boolean, val user: UserInfo? = null) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

data class LoginFormState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
) 