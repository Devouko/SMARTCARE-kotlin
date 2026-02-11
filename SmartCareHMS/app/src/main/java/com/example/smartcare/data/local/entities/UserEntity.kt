package com.example.smartcare.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartcare.domain.model.enums.UserRole

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val role: UserRole,
    val profileImageUrl: String?,
    val isEmailVerified: Boolean,
    val isPhoneVerified: Boolean,
    val isActive: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
