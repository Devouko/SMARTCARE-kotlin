package com.example.smartcare.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartcare.domain.model.TestResult
import com.example.smartcare.domain.model.enums.LabTestStatus

@Entity(tableName = "lab_reports")
data class LabReportEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val patientName: String,
    val doctorId: String,
    val doctorName: String,
    val testName: String,
    val testType: String,
    val status: LabTestStatus,
    val orderedDate: Long,
    val completedDate: Long?,
    val results: List<TestResult>,
    val reportUrl: String?,
    val notes: String?,
    val isCritical: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
