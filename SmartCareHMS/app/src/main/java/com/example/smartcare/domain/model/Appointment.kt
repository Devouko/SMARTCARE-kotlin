package com.example.smartcare.domain.model

import com.example.smartcare.domain.model.enums.AppointmentStatus

data class Appointment(
    val id: String,
    val patientId: String,
    val patientName: String,
    val doctorId: String,
    val doctorName: String,
    val specialization: String,
    val appointmentDate: Long,
    val timeSlot: String,
    val status: AppointmentStatus,
    val reason: String,
    val notes: String? = null,
    val consultationFee: Double,
    val isPaid: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)
