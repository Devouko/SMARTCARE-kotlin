package com.example.smartcare.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartcare.domain.model.enums.AppointmentStatus

@Entity(tableName = "appointments")
data class AppointmentEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val patientName: String,
    val doctorId: String,
    val doctorName: String,
    val specialization: String,
    val appointmentDate: Long,
    val timeSlot: String,
    val status: AppointmentStatus,
    val reason: String,
    val notes: String?,
    val consultationFee: Double,
    val isPaid: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
