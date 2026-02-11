package com.example.smartcare.domain.model

import com.example.smartcare.domain.model.enums.UserRole

/**
 * Domain model representing a user in the system
 */
data class User(
    val id: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val role: UserRole,
    val profileImageUrl: String? = null,
    val isEmailVerified: Boolean = false,
    val isPhoneVerified: Boolean = false,
    val isActive: Boolean = true,
    val createdAt: Long,
    val updatedAt: Long
) {
    /**
     * Get the full name of the user
     */
    val fullName: String
        get() = "$firstName $lastName"

    /**
     * Get the initials of the user
     */
    val initials: String
        get() = "${firstName.firstOrNull()?.uppercase() ?: ""}${lastName.firstOrNull()?.uppercase() ?: ""}"

    /**
     * Check if the user has administrative privileges
     */
    fun isAdmin(): Boolean = role == UserRole.ADMIN

    /**
     * Check if the user is a healthcare provider (Doctor or Nurse)
     */
    fun isHealthcareProvider(): Boolean = 
        role in listOf(UserRole.DOCTOR, UserRole.NURSE)

    /**
     * Check if the user is a patient
     */
    fun isPatient(): Boolean = role == UserRole.PATIENT
}
