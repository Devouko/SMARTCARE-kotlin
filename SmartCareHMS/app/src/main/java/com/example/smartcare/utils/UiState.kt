package com.example.smartcare.utils

/**
 * Represents the UI state for screens
 * Used with Compose State to manage screen-level states
 */
sealed interface UiState<out T> {
    /**
     * Initial idle state before any action
     */
    data object Idle : UiState<Nothing>

    /**
     * Loading state during data fetch
     */
    data object Loading : UiState<Nothing>

    /**
     * Success state with data
     */
    data class Success<T>(val data: T) : UiState<T>

    /**
     * Error state with message
     */
    data class Error(val message: String) : UiState<Nothing>
}

/**
 * Extension function to check if UiState is loading
 */
fun <T> UiState<T>.isLoading(): Boolean = this is UiState.Loading

/**
 * Extension function to check if UiState is success
 */
fun <T> UiState<T>.isSuccess(): Boolean = this is UiState.Success

/**
 * Extension function to check if UiState is error
 */
fun <T> UiState<T>.isError(): Boolean = this is UiState.Error

/**
 * Extension function to get data from success state
 */
fun <T> UiState<T>.getDataOrNull(): T? = (this as? UiState.Success)?.data
