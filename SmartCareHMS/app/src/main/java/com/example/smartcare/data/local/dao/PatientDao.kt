package com.example.smartcare.data.local.dao

import androidx.room.*
import com.example.smartcare.data.local.entities.PatientEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {
    @Query("SELECT * FROM patients WHERE id = :patientId")
    fun getPatientById(patientId: String): Flow<PatientEntity?>

    @Query("SELECT * FROM patients WHERE userId = :userId")
    fun getPatientByUserId(userId: String): Flow<PatientEntity?>

    @Query("SELECT * FROM patients")
    fun getAllPatients(): Flow<List<PatientEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPatient(patient: PatientEntity)

    @Update
    suspend fun updatePatient(patient: PatientEntity)

    @Delete
    suspend fun deletePatient(patient: PatientEntity)
}
