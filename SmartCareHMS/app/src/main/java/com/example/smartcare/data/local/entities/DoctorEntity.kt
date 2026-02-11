package com.example.smartcare.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartcare.domain.model.TimeSlot

@Entity(tableName = "doctors")
data class DoctorEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val firstName: String,
    val lastName: String,
    val specialization: String,
    val qualification: String,
    val experience: Int,
    val licenseNumber: String,
    val phoneNumber: String,
    val email: String,
    val consultationFee: Double,
    val availableDays: List<String>,
    val availableTimeSlots: List<TimeSlot>,
    val rating: Double,
    val totalReviews: Int,
    val profileImageUrl: String?,
    val bio: String?,
    val isAvailable: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
