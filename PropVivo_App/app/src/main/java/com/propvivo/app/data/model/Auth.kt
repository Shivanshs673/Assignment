package com.propvivo.app.data.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)

data class LoginResponse(
    @SerializedName("token")
    val token: String,
    @SerializedName("refreshToken")
    val refreshToken: String,
    @SerializedName("expiresAt")
    val expiresAt: String,
    @SerializedName("user")
    val user: UserInfo
)

data class UserInfo(
    @SerializedName("id")
    val id: String,
    @SerializedName("firstName")
    val firstName: String?,
    @SerializedName("lastName")
    val lastName: String?,
    @SerializedName("email")
    val email: String?,
    @SerializedName("employeeId")
    val employeeId: String?,
    @SerializedName("department")
    val department: String?,
    @SerializedName("position")
    val position: String?,
    @SerializedName("role")
    val role: UserRole
) {
    val fullName: String
        get() = "${firstName ?: ""} ${lastName ?: ""}".trim()
} 