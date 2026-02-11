package com.example.smartcare.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.smartcare.data.local.dao.*
import com.example.smartcare.data.local.entities.*

@Database(
    entities = [
        UserEntity::class,
        PatientEntity::class,
        DoctorEntity::class,
        AppointmentEntity::class,
        PrescriptionEntity::class,
        LabReportEntity::class,
        BillingEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class SmartCareDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun patientDao(): PatientDao
    abstract fun doctorDao(): DoctorDao
    abstract fun appointmentDao(): AppointmentDao
    abstract fun prescriptionDao(): PrescriptionDao
    abstract fun labReportDao(): LabReportDao
    abstract fun billingDao(): BillingDao
}
