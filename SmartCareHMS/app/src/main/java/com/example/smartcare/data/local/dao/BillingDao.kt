package com.example.smartcare.data.local.dao

import androidx.room.*
import com.example.smartcare.data.local.entities.BillingEntity
import com.example.smartcare.domain.model.enums.PaymentStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface BillingDao {
    @Query("SELECT * FROM billing WHERE id = :billingId")
    fun getBillingById(billingId: String): Flow<BillingEntity?>

    @Query("SELECT * FROM billing WHERE patientId = :patientId ORDER BY createdAt DESC")
    fun getBillingByPatient(patientId: String): Flow<List<BillingEntity>>

    @Query("SELECT * FROM billing WHERE paymentStatus = :status")
    fun getBillingByStatus(status: PaymentStatus): Flow<List<BillingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBilling(billing: BillingEntity)

    @Update
    suspend fun updateBilling(billing: BillingEntity)

    @Delete
    suspend fun deleteBilling(billing: BillingEntity)
}
