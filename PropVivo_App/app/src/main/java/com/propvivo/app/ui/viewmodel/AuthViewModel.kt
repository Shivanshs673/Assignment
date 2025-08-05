package com.propvivo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.propvivo.app.data.model.LoginRequest
import com.propvivo.app.domain.repository.AuthRepository
import com.propvivo.app.ui.state.AuthUiState
import com.propvivo.app.ui.state.LoginFormState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Initial)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _loginFormState = MutableStateFlow(LoginFormState())
    val loginFormState: StateFlow<LoginFormState> = _loginFormState.asStateFlow()

    init {
        checkAuthState()
    }

    private fun checkAuthState() {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            try {
                val isLoggedIn = authRepository.isLoggedIn()
                if (isLoggedIn) {
                    _uiState.value = AuthUiState.Success(true)
                } else {
                    _uiState.value = AuthUiState.Success(false)
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginFormState.value = _loginFormState.value.copy(
                isLoading = true,
                error = null
            )
            
            try {
                val request = LoginRequest(email, password)
                authRepository.login(request)
                    .fold(
                        onSuccess = { response ->
                            _uiState.value = AuthUiState.Success(true, response.user)
                            _loginFormState.value = _loginFormState.value.copy(
                                isLoading = false
                            )
                        },
                        onFailure = { exception ->
                            _uiState.value = AuthUiState.Error(exception.message ?: "Login failed")
                            _loginFormState.value = _loginFormState.value.copy(
                                isLoading = false,
                                error = exception.message ?: "Login failed"
                            )
                        }
                    )
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Unknown error occurred")
                _loginFormState.value = _loginFormState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            try {
                authRepository.logout()
                _uiState.value = AuthUiState.Success(false)
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Logout failed")
            }
        }
    }

    fun updateEmail(email: String) {
        _loginFormState.value = _loginFormState.value.copy(email = email)
    }

    fun updatePassword(password: String) {
        _loginFormState.value = _loginFormState.value.copy(password = password)
    }

    fun clearError() {
        _loginFormState.value = _loginFormState.value.copy(error = null)
        _uiState.value = AuthUiState.Success(_uiState.value is AuthUiState.Success)
    }
} 