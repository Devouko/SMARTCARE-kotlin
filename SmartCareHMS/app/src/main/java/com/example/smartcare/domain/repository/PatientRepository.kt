package com.example.smartcare.domain.repository

import com.example.smartcare.domain.model.Patient
import com.example.smartcare.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PatientRepository {
    fun getPatientById(patientId: String): Flow<Resource<Patient>>
    fun getPatientByUserId(userId: String): Flow<Resource<Patient>>
    suspend fun updatePatient(patient: Patient): Flow<Resource<Unit>>
    suspend fun createPatient(patient: Patient): Flow<Resource<Unit>>
}
