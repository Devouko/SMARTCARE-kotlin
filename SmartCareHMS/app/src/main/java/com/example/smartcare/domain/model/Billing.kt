package com.example.smartcare.domain.model

import com.example.smartcare.domain.model.enums.PaymentStatus

data class Billing(
    val id: String,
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
    val paymentMethod: String? = null,
    val transactionId: String? = null,
    val dueDate: Long,
    val paidDate: Long? = null,
    val createdAt: Long,
    val updatedAt: Long
)

data class BillingItem(
    val description: String,
    val quantity: Int,
    val unitPrice: Double,
    val totalPrice: Double
)
