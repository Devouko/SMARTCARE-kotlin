package com.example.smartcare.domain.model

data class Doctor(
    val id: String,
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
    val rating: Double = 0.0,
    val totalReviews: Int = 0,
    val profileImageUrl: String? = null,
    val bio: String? = null,
    val isAvailable: Boolean = true,
    val createdAt: Long,
    val updatedAt: Long
) {
    val fullName: String get() = "Dr. $firstName $lastName"
}

data class TimeSlot(
    val startTime: String,
    val endTime: String
)
