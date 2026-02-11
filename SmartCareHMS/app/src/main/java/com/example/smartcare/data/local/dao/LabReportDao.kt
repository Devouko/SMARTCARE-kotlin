package com.example.smartcare.data.local.dao

import androidx.room.*
import com.example.smartcare.data.local.entities.LabReportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LabReportDao {
    @Query("SELECT * FROM lab_reports WHERE id = :reportId")
    fun getLabReportById(reportId: String): Flow<LabReportEntity?>

    @Query("SELECT * FROM lab_reports WHERE patientId = :patientId ORDER BY orderedDate DESC")
    fun getLabReportsByPatient(patientId: String): Flow<List<LabReportEntity>>

    @Query("SELECT * FROM lab_reports WHERE isCritical = 1")
    fun getCriticalLabReports(): Flow<List<LabReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLabReport(report: LabReportEntity)

    @Update
    suspend fun updateLabReport(report: LabReportEntity)

    @Delete
    suspend fun deleteLabReport(report: LabReportEntity)
}
