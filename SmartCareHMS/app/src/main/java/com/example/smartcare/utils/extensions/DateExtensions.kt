package com.example.smartcare.utils.extensions

import com.example.smartcare.utils.Constants
import java.text.SimpleDateFormat
import java.util.*

fun Long.toDateString(format: String = Constants.DATE_FORMAT_DISPLAY): String {
    return try {
        val sdf = SimpleDateFormat(format, Locale.getDefault())
        sdf.format(Date(this))
    } catch (e: Exception) {
        ""
    }
}

fun Long.toTimeString(format: String = Constants.TIME_FORMAT_DISPLAY): String {
    return try {
        val sdf = SimpleDateFormat(format, Locale.getDefault())
        sdf.format(Date(this))
    } catch (e: Exception) {
        ""
    }
}

fun Long.isToday(): Boolean {
    val today = Calendar.getInstance()
    val date = Calendar.getInstance().apply { timeInMillis = this@isToday }
    return today.get(Calendar.YEAR) == date.get(Calendar.YEAR) &&
            today.get(Calendar.DAY_OF_YEAR) == date.get(Calendar.DAY_OF_YEAR)
}

fun Long.isFuture(): Boolean = this > System.currentTimeMillis()
