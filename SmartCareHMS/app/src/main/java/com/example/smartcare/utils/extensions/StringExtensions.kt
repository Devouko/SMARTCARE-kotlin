package com.example.smartcare.utils.extensions

fun String.isValidEmail(): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(this).matches()
}

fun String.capitalizeWords(): String {
    return split(" ").joinToString(" ") { word ->
        word.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
    }
}

fun String.maskPhoneNumber(): String {
    return if (length >= 10) {
        "******${takeLast(4)}"
    } else this
}

fun String.maskEmail(): String {
    val parts = split("@")
    return if (parts.size == 2) {
        val username = parts[0]
        val masked = if (username.length > 2) {
            "${username.take(2)}***"
        } else "***"
        "$masked@${parts[1]}"
    } else this
}
