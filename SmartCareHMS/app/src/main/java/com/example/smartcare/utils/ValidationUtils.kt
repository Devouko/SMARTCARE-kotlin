package com.example.smartcare.utils

import com.example.smartcare.utils.Constants.EMAIL_PATTERN
import com.example.smartcare.utils.Constants.MAX_NAME_LENGTH
import com.example.smartcare.utils.Constants.MAX_PASSWORD_LENGTH
import com.example.smartcare.utils.Constants.MAX_PHONE_LENGTH
import com.example.smartcare.utils.Constants.MIN_NAME_LENGTH
import com.example.smartcare.utils.Constants.MIN_PASSWORD_LENGTH
import com.example.smartcare.utils.Constants.MIN_PHONE_LENGTH
import com.example.smartcare.utils.Constants.PHONE_PATTERN

object ValidationUtils {

    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && EMAIL_PATTERN.matches(email)
    }

    fun isValidPassword(password: String): Boolean {
        return password.length in MIN_PASSWORD_LENGTH..MAX_PASSWORD_LENGTH
    }

    fun isValidName(name: String): Boolean {
        return name.length in MIN_NAME_LENGTH..MAX_NAME_LENGTH && name.all { it.isLetter() || it.isWhitespace() }
    }

    fun isValidPhoneNumber(phone: String): Boolean {
        return phone.length in MIN_PHONE_LENGTH..MAX_PHONE_LENGTH && PHONE_PATTERN.matches(phone)
    }

    fun getEmailError(email: String): String? {
        return when {
            email.isBlank() -> "Email is required"
            !isValidEmail(email) -> "Invalid email format"
            else -> null
        }
    }

    fun getPasswordError(password: String): String? {
        return when {
            password.isBlank() -> "Password is required"
            password.length < MIN_PASSWORD_LENGTH -> "Password must be at least $MIN_PASSWORD_LENGTH characters"
            password.length > MAX_PASSWORD_LENGTH -> "Password must not exceed $MAX_PASSWORD_LENGTH characters"
            else -> null
        }
    }

    fun getNameError(name: String): String? {
        return when {
            name.isBlank() -> "Name is required"
            name.length < MIN_NAME_LENGTH -> "Name must be at least $MIN_NAME_LENGTH characters"
            name.length > MAX_NAME_LENGTH -> "Name must not exceed $MAX_NAME_LENGTH characters"
            !name.all { it.isLetter() || it.isWhitespace() } -> "Name must contain only letters"
            else -> null
        }
    }

    fun getPhoneError(phone: String): String? {
        return when {
            phone.isBlank() -> "Phone number is required"
            !isValidPhoneNumber(phone) -> "Invalid phone number format"
            else -> null
        }
    }
}
