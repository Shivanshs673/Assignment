package com.propvivo.app.data.model

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("id")
    val id: String,
    @SerializedName("firstName")
    val firstName: String?,
    @SerializedName("lastName")
    val lastName: String?,
    @SerializedName("email")
    val email: String?,
    @SerializedName("phoneNumber")
    val phoneNumber: String?,
    @SerializedName("employeeId")
    val employeeId: String?,
    @SerializedName("department")
    val department: String?,
    @SerializedName("position")
    val position: String?,
    @SerializedName("managerId")
    val managerId: String?,
    @SerializedName("managerName")
    val managerName: String?,
    @SerializedName("role")
    val role: UserRole,
    @SerializedName("status")
    val status: Status,
    @SerializedName("lastLoginDate")
    val lastLoginDate: String?,
    @SerializedName("profileImageUrl")
    val profileImageUrl: String?
) {
    val fullName: String
        get() = "${firstName ?: ""} ${lastName ?: ""}".trim()
}

enum class UserRole {
    @SerializedName("Employee")
    EMPLOYEE,
    @SerializedName("Superior")
    SUPERIOR
}

enum class Status {
    @SerializedName("Active")
    ACTIVE,
    @SerializedName("Inactive")
    INACTIVE
} 