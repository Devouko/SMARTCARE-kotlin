package com.example.smartcare.data.local.database

import androidx.room.TypeConverter
import com.example.smartcare.domain.model.*
import com.example.smartcare.domain.model.enums.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromStringList(value: List<String>): String = gson.toJson(value)

    @TypeConverter
    fun toStringList(value: String): List<String> = 
        gson.fromJson(value, object : TypeToken<List<String>>() {}.type)

    @TypeConverter
    fun fromMedicationList(value: List<Medication>): String = gson.toJson(value)

    @TypeConverter
    fun toMedicationList(value: String): List<Medication> = 
        gson.fromJson(value, object : TypeToken<List<Medication>>() {}.type)

    @TypeConverter
    fun fromBillingItemList(value: List<BillingItem>): String = gson.toJson(value)

    @TypeConverter
    fun toBillingItemList(value: String): List<BillingItem> = 
        gson.fromJson(value, object : TypeToken<List<BillingItem>>() {}.type)

    @TypeConverter
    fun fromTestResultList(value: List<TestResult>): String = gson.toJson(value)

    @TypeConverter
    fun toTestResultList(value: String): List<TestResult> = 
        gson.fromJson(value, object : TypeToken<List<TestResult>>() {}.type)

    @TypeConverter
    fun fromTimeSlotList(value: List<TimeSlot>): String = gson.toJson(value)

    @TypeConverter
    fun toTimeSlotList(value: String): List<TimeSlot> = 
        gson.fromJson(value, object : TypeToken<List<TimeSlot>>() {}.type)

    @TypeConverter
    fun fromUserRole(value: UserRole): String = value.name

    @TypeConverter
    fun toUserRole(value: String): UserRole = UserRole.valueOf(value)

    @TypeConverter
    fun fromGender(value: Gender): String = value.name

    @TypeConverter
    fun toGender(value: String): Gender = Gender.valueOf(value)

    @TypeConverter
    fun fromBloodGroup(value: BloodGroup): String = value.name

    @TypeConverter
    fun toBloodGroup(value: String): BloodGroup = BloodGroup.valueOf(value)

    @TypeConverter
    fun fromAppointmentStatus(value: AppointmentStatus): String = value.name

    @TypeConverter
    fun toAppointmentStatus(value: String): AppointmentStatus = AppointmentStatus.valueOf(value)

    @TypeConverter
    fun fromPrescriptionStatus(value: PrescriptionStatus): String = value.name

    @TypeConverter
    fun toPrescriptionStatus(value: String): PrescriptionStatus = PrescriptionStatus.valueOf(value)

    @TypeConverter
    fun fromLabTestStatus(value: LabTestStatus): String = value.name

    @TypeConverter
    fun toLabTestStatus(value: String): LabTestStatus = LabTestStatus.valueOf(value)

    @TypeConverter
    fun fromPaymentStatus(value: PaymentStatus): String = value.name

    @TypeConverter
    fun toPaymentStatus(value: String): PaymentStatus = PaymentStatus.valueOf(value)
}
