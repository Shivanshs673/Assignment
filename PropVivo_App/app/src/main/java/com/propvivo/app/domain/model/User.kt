package com.propvivo.app.domain.model

enum class UserRole {
    EMPLOYEE,
    SUPERIOR
}

data class User(
    val id: String,
    val username: String,
    val email: String,
    val role: UserRole,
    val firstName: String,
    val lastName: String,
    val department: String?
)
