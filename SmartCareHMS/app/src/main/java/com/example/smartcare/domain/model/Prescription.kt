package com.example.smartcare.domain.model

import com.example.smartcare.domain.model.enums.PrescriptionStatus

data class Prescription(
    val id: String,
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

data class Medication(
    val name: String,
    val dosage: String,
    val frequency: String,
    val duration: String,
    val instructions: String? = null
)
