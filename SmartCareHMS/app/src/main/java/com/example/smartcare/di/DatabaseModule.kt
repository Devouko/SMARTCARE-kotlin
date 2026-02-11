package com.example.smartcare.di

import android.content.Context
import androidx.room.Room
import com.example.smartcare.data.local.dao.*
import com.example.smartcare.data.local.database.SmartCareDatabase
import com.example.smartcare.utils.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideSmartCareDatabase(@ApplicationContext context: Context): SmartCareDatabase {
        return Room.databaseBuilder(
            context,
            SmartCareDatabase::class.java,
            Constants.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideUserDao(database: SmartCareDatabase): UserDao = database.userDao()

    @Provides
    fun providePatientDao(database: SmartCareDatabase): PatientDao = database.patientDao()

    @Provides
    fun provideDoctorDao(database: SmartCareDatabase): DoctorDao = database.doctorDao()

    @Provides
    fun provideAppointmentDao(database: SmartCareDatabase): AppointmentDao = database.appointmentDao()

    @Provides
    fun providePrescriptionDao(database: SmartCareDatabase): PrescriptionDao = database.prescriptionDao()

    @Provides
    fun provideLabReportDao(database: SmartCareDatabase): LabReportDao = database.labReportDao()

    @Provides
    fun provideBillingDao(database: SmartCareDatabase): BillingDao = database.billingDao()
}
