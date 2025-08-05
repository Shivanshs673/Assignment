package com.propvivo.app.domain.repository

import com.propvivo.app.data.model.LoginRequest
import com.propvivo.app.data.model.LoginResponse
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(request: LoginRequest): Result<LoginResponse>
    suspend fun logout()
    suspend fun saveAuthToken(token: String)
    suspend fun getAuthToken(): String?
    suspend fun clearAuthToken()
    suspend fun isLoggedIn(): Boolean
    fun getAuthTokenFlow(): Flow<String?>
}
