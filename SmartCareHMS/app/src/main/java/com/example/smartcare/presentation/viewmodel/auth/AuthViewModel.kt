package com.example.smartcare.presentation.viewmodel.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartcare.domain.model.User
import com.example.smartcare.domain.usecase.auth.LoginUseCase
import com.example.smartcare.domain.usecase.auth.LogoutUseCase
import com.example.smartcare.domain.usecase.auth.RegisterUseCase
import com.example.smartcare.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _loginState = MutableStateFlow<Resource<User>>(Resource.Idle())
    val loginState: StateFlow<Resource<User>> = _loginState.asStateFlow()

    private val _registerState = MutableStateFlow<Resource<User>>(Resource.Idle())
    val registerState: StateFlow<Resource<User>> = _registerState.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            loginUseCase(email, password).collect { result ->
                _loginState.value = result
            }
        }
    }

    fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phoneNumber: String
    ) {
        viewModelScope.launch {
            registerUseCase(email, password, firstName, lastName, phoneNumber).collect { result ->
                _registerState.value = result
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase().collect { }
        }
    }

    fun resetLoginState() {
        _loginState.value = Resource.Idle()
    }

    fun resetRegisterState() {
        _registerState.value = Resource.Idle()
    }
}
