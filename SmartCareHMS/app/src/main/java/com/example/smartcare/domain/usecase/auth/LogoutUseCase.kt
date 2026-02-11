package com.example.smartcare.domain.usecase.auth

import com.example.smartcare.domain.repository.AuthRepository
import com.example.smartcare.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): Flow<Resource<Unit>> {
        return authRepository.logout()
    }
}
