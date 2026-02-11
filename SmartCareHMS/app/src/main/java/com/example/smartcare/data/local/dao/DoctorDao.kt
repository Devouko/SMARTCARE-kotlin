package com.example.smartcare.data.local.dao

import androidx.room.*
import com.example.smartcare.data.local.entities.DoctorEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DoctorDao {
    @Query("SELECT * FROM doctors WHERE id = :doctorId")
    fun getDoctorById(doctorId: String): Flow<DoctorEntity?>

    @Query("SELECT * FROM doctors WHERE isAvailable = 1")
    fun getAvailableDoctors(): Flow<List<DoctorEntity>>

    @Query("SELECT * FROM doctors WHERE specialization = :specialization")
    fun getDoctorsBySpecialization(specialization: String): Flow<List<DoctorEntity>>

    @Query("SELECT * FROM doctors")
    fun getAllDoctors(): Flow<List<DoctorEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDoctor(doctor: DoctorEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDoctors(doctors: List<DoctorEntity>)

    @Update
    suspend fun updateDoctor(doctor: DoctorEntity)

    @Delete
    suspend fun deleteDoctor(doctor: DoctorEntity)
}
