package com.example.smartcare.data.local.dao

import androidx.room.*
import com.example.smartcare.data.local.entities.AppointmentEntity
import com.example.smartcare.domain.model.enums.AppointmentStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface AppointmentDao {
    @Query("SELECT * FROM appointments WHERE id = :appointmentId")
    fun getAppointmentById(appointmentId: String): Flow<AppointmentEntity?>

    @Query("SELECT * FROM appointments WHERE patientId = :patientId ORDER BY appointmentDate DESC")
    fun getAppointmentsByPatient(patientId: String): Flow<List<AppointmentEntity>>

    @Query("SELECT * FROM appointments WHERE doctorId = :doctorId ORDER BY appointmentDate DESC")
    fun getAppointmentsByDoctor(doctorId: String): Flow<List<AppointmentEntity>>

    @Query("SELECT * FROM appointments WHERE status = :status ORDER BY appointmentDate DESC")
    fun getAppointmentsByStatus(status: AppointmentStatus): Flow<List<AppointmentEntity>>

    @Query("SELECT * FROM appointments WHERE appointmentDate >= :startDate AND appointmentDate <= :endDate")
    fun getAppointmentsByDateRange(startDate: Long, endDate: Long): Flow<List<AppointmentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointment(appointment: AppointmentEntity)

    @Update
    suspend fun updateAppointment(appointment: AppointmentEntity)

    @Delete
    suspend fun deleteAppointment(appointment: AppointmentEntity)
}
