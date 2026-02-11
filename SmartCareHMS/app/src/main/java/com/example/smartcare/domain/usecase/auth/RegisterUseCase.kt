package com.example.smartcare.domain.usecase.auth

import com.example.smartcare.domain.model.User
import com.example.smartcare.domain.repository.AuthRepository
import com.example.smartcare.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phoneNumber: String
    ): Flow<Resource<User>> {
        return authRepository.register(email, password, firstName, lastName, phoneNumber)
    }
}
