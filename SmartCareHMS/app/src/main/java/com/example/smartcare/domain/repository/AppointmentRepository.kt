package com.example.smartcare.domain.repository

import com.example.smartcare.domain.model.Appointment
import com.example.smartcare.domain.model.enums.AppointmentStatus
import com.example.smartcare.utils.Resource
import kotlinx.coroutines.flow.Flow

interface AppointmentRepository {
    fun getAppointmentById(appointmentId: String): Flow<Resource<Appointment>>
    fun getAppointmentsByPatient(patientId: String): Flow<Resource<List<Appointment>>>
    fun getAppointmentsByDoctor(doctorId: String): Flow<Resource<List<Appointment>>>
    suspend fun bookAppointment(appointment: Appointment): Flow<Resource<Unit>>
    suspend fun updateAppointmentStatus(appointmentId: String, status: AppointmentStatus): Flow<Resource<Unit>>
    suspend fun cancelAppointment(appointmentId: String): Flow<Resource<Unit>>
}
