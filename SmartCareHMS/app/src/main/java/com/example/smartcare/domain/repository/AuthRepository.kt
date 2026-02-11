package com.example.smartcare.domain.repository

import com.example.smartcare.domain.model.User
import com.example.smartcare.utils.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(email: String, password: String): Flow<Resource<User>>
    suspend fun register(email: String, password: String, firstName: String, lastName: String, phoneNumber: String): Flow<Resource<User>>
    suspend fun logout(): Flow<Resource<Unit>>
    suspend fun resetPassword(email: String): Flow<Resource<Unit>>
    suspend fun getCurrentUser(): Flow<Resource<User?>>
    suspend fun isUserLoggedIn(): Boolean
}
