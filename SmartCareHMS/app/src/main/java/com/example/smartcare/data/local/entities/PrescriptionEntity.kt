package com.example.smartcare.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartcare.domain.model.Medication
import com.example.smartcare.domain.model.enums.PrescriptionStatus

@Entity(tableName = "prescriptions")
data class PrescriptionEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val patientName: String,
    val doctorId: String,
    val doctorName: String,
    val appointmentId: String?,
    val diagnosis: String,
    val medications: List<Medication>,
    val instructions: String?,
    val status: PrescriptionStatus,
    val validUntil: Long,
    val createdAt: Long,
    val updatedAt: Long
)
