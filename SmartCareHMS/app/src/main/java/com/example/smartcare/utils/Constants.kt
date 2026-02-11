package com.example.smartcare.utils

/**
 * Application-wide constants
 */
object Constants {
    
    // Database
    const val DATABASE_NAME = "smartcare_database"
    const val DATABASE_VERSION = 1
    
    // Network
    const val BASE_URL = "https://api.smartcare.com/v1/"
    const val TIMEOUT_CONNECT = 30L // seconds
    const val TIMEOUT_READ = 30L // seconds
    const val TIMEOUT_WRITE = 30L // seconds
    
    // DataStore
    const val PREFERENCES_NAME = "smartcare_preferences"
    const val USER_PREFERENCES_NAME = "user_preferences.pb"
    
    // Shared Preferences (for non-sensitive data)
    const val PREF_IS_FIRST_LAUNCH = "is_first_launch"
    const val PREF_THEME_MODE = "theme_mode"
    const val PREF_LANGUAGE = "language"
    
    // Session
    const val SESSION_TIMEOUT_MINUTES = 30
    const val AUTH_TOKEN_KEY = "auth_token"
    const val REFRESH_TOKEN_KEY = "refresh_token"
    const val USER_ID_KEY = "user_id"
    const val USER_ROLE_KEY = "user_role"
    
    // Pagination
    const val PAGE_SIZE = 20
    const val PREFETCH_DISTANCE = 5
    
    // Date & Time
    const val DATE_FORMAT_DISPLAY = "MMM dd, yyyy"
    const val DATE_FORMAT_API = "yyyy-MM-dd"
    const val TIME_FORMAT_DISPLAY = "hh:mm a"
    const val TIME_FORMAT_API = "HH:mm:ss"
    const val DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss"
    
    // Validation
    const val MIN_PASSWORD_LENGTH = 8
    const val MAX_PASSWORD_LENGTH = 128
    const val MIN_NAME_LENGTH = 2
    const val MAX_NAME_LENGTH = 100
    const val MIN_PHONE_LENGTH = 10
    const val MAX_PHONE_LENGTH = 15
    
    // File Upload
    const val MAX_IMAGE_SIZE_MB = 5
    const val MAX_DOCUMENT_SIZE_MB = 10
    const val ALLOWED_IMAGE_TYPES = "image/jpeg,image/png,image/jpg"
    const val ALLOWED_DOCUMENT_TYPES = "application/pdf"
    
    // Appointment
    const val APPOINTMENT_SLOT_DURATION_MINUTES = 30
    const val MIN_ADVANCE_BOOKING_HOURS = 2
    const val MAX_ADVANCE_BOOKING_DAYS = 30
    
    // Notification Channels
    const val CHANNEL_ID_APPOINTMENTS = "appointments"
    const val CHANNEL_ID_REMINDERS = "reminders"
    const val CHANNEL_ID_EMERGENCY = "emergency"
    const val CHANNEL_ID_GENERAL = "general"
    
    // WorkManager Tags
    const val WORK_TAG_SYNC = "sync_work"
    const val WORK_TAG_NOTIFICATION = "notification_work"
    const val WORK_TAG_CLEANUP = "cleanup_work"
    
    // Cache
    const val CACHE_MAX_AGE_MINUTES = 60
    const val CACHE_MAX_STALE_DAYS = 7
    
    // Error Messages
    const val ERROR_NETWORK = "Network error. Please check your connection."
    const val ERROR_UNKNOWN = "An unexpected error occurred."
    const val ERROR_TIMEOUT = "Request timed out. Please try again."
    const val ERROR_UNAUTHORIZED = "Session expired. Please login again."
    const val ERROR_NOT_FOUND = "Resource not found."
    const val ERROR_SERVER = "Server error. Please try again later."
    
    // Firebase Collections
    const val COLLECTION_USERS = "users"
    const val COLLECTION_PATIENTS = "patients"
    const val COLLECTION_DOCTORS = "doctors"
    const val COLLECTION_APPOINTMENTS = "appointments"
    const val COLLECTION_PRESCRIPTIONS = "prescriptions"
    const val COLLECTION_LAB_REPORTS = "lab_reports"
    const val COLLECTION_BILLING = "billing"
    
    // Deep Links
    const val DEEP_LINK_SCHEME = "smartcare"
    const val DEEP_LINK_HOST = "app"
    
    // Regex Patterns
    val EMAIL_PATTERN = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+".toRegex()
    val PHONE_PATTERN = "^[+]?[0-9]{10,15}$".toRegex()
    
    // Encryption
    const val ENCRYPTION_ALGORITHM = "AES/GCM/NoPadding"
    const val KEY_ALIAS = "smartcare_key"
}
