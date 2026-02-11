package com.example.smartcare.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartcare.domain.model.BillingItem
import com.example.smartcare.domain.model.enums.PaymentStatus

@Entity(tableName = "billing")
data class BillingEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val patientName: String,
    val appointmentId: String?,
    val items: List<BillingItem>,
    val subtotal: Double,
    val tax: Double,
    val discount: Double,
    val totalAmount: Double,
    val paidAmount: Double,
    val balanceAmount: Double,
    val paymentStatus: PaymentStatus,
    val paymentMethod: String?,
    val transactionId: String?,
    val dueDate: Long,
    val paidDate: Long?,
    val createdAt: Long,
    val updatedAt: Long
)
