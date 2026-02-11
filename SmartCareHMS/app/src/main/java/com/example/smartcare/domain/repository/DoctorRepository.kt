package com.example.smartcare.domain.repository

import com.example.smartcare.domain.model.Doctor
import com.example.smartcare.utils.Resource
import kotlinx.coroutines.flow.Flow

interface DoctorRepository {
    fun getDoctorById(doctorId: String): Flow<Resource<Doctor>>
    fun getAllDoctors(): Flow<Resource<List<Doctor>>>
    fun getAvailableDoctors(): Flow<Resource<List<Doctor>>>
    fun getDoctorsBySpecialization(specialization: String): Flow<Resource<List<Doctor>>>
}
