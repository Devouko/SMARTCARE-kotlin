package com.example.smartcare.domain.model

import com.example.smartcare.domain.model.enums.BloodGroup
import com.example.smartcare.domain.model.enums.Gender

data class Patient(
    val id: String,
    val userId: String,
    val firstName: String,
    val lastName: String,
    val dateOfBirth: Long,
    val gender: Gender,
    val bloodGroup: BloodGroup,
    val phoneNumber: String,
    val email: String,
    val address: String,
    val emergencyContactName: String,
    val emergencyContactPhone: String,
    val allergies: List<String> = emptyList(),
    val chronicConditions: List<String> = emptyList(),
    val currentMedications: List<String> = emptyList(),
    val insuranceProvider: String? = null,
    val insuranceNumber: String? = null,
    val profileImageUrl: String? = null,
    val createdAt: Long,
    val updatedAt: Long
) {
    val fullName: String get() = "$firstName $lastName"
    val age: Int get() = ((System.currentTimeMillis() - dateOfBirth) / (1000L * 60 * 60 * 24 * 365)).toInt()
}
