package com.example.smartcare.domain.usecase.auth

import com.example.smartcare.domain.model.User
import com.example.smartcare.domain.repository.AuthRepository
import com.example.smartcare.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Flow<Resource<User>> {
        return authRepository.login(email, password)
    }
}
