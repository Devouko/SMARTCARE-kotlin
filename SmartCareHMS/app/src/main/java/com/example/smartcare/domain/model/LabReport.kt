package com.example.smartcare.domain.model

import com.example.smartcare.domain.model.enums.LabTestStatus

data class LabReport(
    val id: String,
    val patientId: String,
    val patientName: String,
    val doctorId: String,
    val doctorName: String,
    val testName: String,
    val testType: String,
    val status: LabTestStatus,
    val orderedDate: Long,
    val completedDate: Long? = null,
    val results: List<TestResult> = emptyList(),
    val reportUrl: String? = null,
    val notes: String? = null,
    val isCritical: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)

data class TestResult(
    val parameter: String,
    val value: String,
    val unit: String,
    val normalRange: String,
    val isAbnormal: Boolean = false
)
