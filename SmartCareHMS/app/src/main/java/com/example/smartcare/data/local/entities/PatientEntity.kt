package com.example.smartcare.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartcare.domain.model.enums.BloodGroup
import com.example.smartcare.domain.model.enums.Gender

@Entity(tableName = "patients")
data class PatientEntity(
    @PrimaryKey val id: String,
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
    val allergies: List<String>,
    val chronicConditions: List<String>,
    val currentMedications: List<String>,
    val insuranceProvider: String?,
    val insuranceNumber: String?,
    val profileImageUrl: String?,
    val createdAt: Long,
    val updatedAt: Long
)
