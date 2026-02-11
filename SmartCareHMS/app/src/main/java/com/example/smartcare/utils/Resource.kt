package com.example.smartcare.utils

/**
 * A generic class that holds a value with its loading status.
 * Used to represent the state of network requests and data operations.
 *
 * @param T The type of data being wrapped
 */
sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null
) {
    /**
     * Represents a successful data loading state
     */
    class Success<T>(data: T) : Resource<T>(data)

    /**
     * Represents an error state with optional data and error message
     */
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)

    /**
     * Represents a loading state with optional cached data
     */
    class Loading<T>(data: T? = null) : Resource<T>(data)

    /**
     * Represents an idle/initial state
     */
    class Idle<T> : Resource<T>()
}
