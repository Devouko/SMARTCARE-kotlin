package com.example.smartcare.data.repository

import com.example.smartcare.data.local.dao.UserDao
import com.example.smartcare.data.local.entities.UserEntity
import com.example.smartcare.domain.model.User
import com.example.smartcare.domain.model.enums.UserRole
import com.example.smartcare.domain.repository.AuthRepository
import com.example.smartcare.utils.Constants
import com.example.smartcare.utils.Resource
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun login(email: String, password: String): Flow<Resource<User>> = flow {
        try {
            emit(Resource.Loading())
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            val userId = result.user?.uid ?: throw Exception("User ID not found")
            
            val userDoc = firestore.collection(Constants.COLLECTION_USERS).document(userId).get().await()
            val user = userDoc.toObject(User::class.java) ?: throw Exception("User data not found")
            
            // Cache user locally
            userDao.insertUser(user.toEntity())
            
            emit(Resource.Success(user))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: Constants.ERROR_UNKNOWN))
        }
    }

    override suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phoneNumber: String
    ): Flow<Resource<User>> = flow {
        try {
            emit(Resource.Loading())
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            val userId = result.user?.uid ?: throw Exception("User ID not found")
            
            val user = User(
                id = userId,
                email = email,
                firstName = firstName,
                lastName = lastName,
                phoneNumber = phoneNumber,
                role = UserRole.PATIENT,
                isEmailVerified = false,
                isPhoneVerified = false,
                isActive = true,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )
            
            firestore.collection(Constants.COLLECTION_USERS).document(userId).set(user).await()
            userDao.insertUser(user.toEntity())
            
            emit(Resource.Success(user))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: Constants.ERROR_UNKNOWN))
        }
    }

    override suspend fun logout(): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firebaseAuth.signOut()
            userDao.deleteAllUsers()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: Constants.ERROR_UNKNOWN))
        }
    }

    override suspend fun resetPassword(email: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())
            firebaseAuth.sendPasswordResetEmail(email).await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: Constants.ERROR_UNKNOWN))
        }
    }

    override suspend fun getCurrentUser(): Flow<Resource<User?>> = flow {
        try {
            emit(Resource.Loading())
            val currentUser = firebaseAuth.currentUser
            if (currentUser != null) {
                val userDoc = firestore.collection(Constants.COLLECTION_USERS)
                    .document(currentUser.uid).get().await()
                val user = userDoc.toObject(User::class.java)
                emit(Resource.Success(user))
            } else {
                emit(Resource.Success(null))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: Constants.ERROR_UNKNOWN))
        }
    }

    override suspend fun isUserLoggedIn(): Boolean {
        return firebaseAuth.currentUser != null
    }

    private fun User.toEntity() = UserEntity(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        phoneNumber = phoneNumber,
        role = role,
        profileImageUrl = profileImageUrl,
        isEmailVerified = isEmailVerified,
        isPhoneVerified = isPhoneVerified,
        isActive = isActive,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
