# SmartCare HMS - Project Structure

## Complete Package Structure

```
com.example.smartcare/
├── data/
│   ├── local/
│   │   ├── dao/
│   │   │   ├── PatientDao.kt
│   │   │   ├── DoctorDao.kt
│   │   │   ├── AppointmentDao.kt
│   │   │   ├── PrescriptionDao.kt
│   │   │   ├── LabReportDao.kt
│   │   │   └── BillingDao.kt
│   │   ├── database/
│   │   │   └── SmartCareDatabase.kt
│   │   ├── entities/
│   │   │   ├── PatientEntity.kt
│   │   │   ├── DoctorEntity.kt
│   │   │   ├── AppointmentEntity.kt
│   │   │   ├── PrescriptionEntity.kt
│   │   │   ├── LabReportEntity.kt
│   │   │   └── BillingEntity.kt
│   │   └── preferences/
│   │       └── UserPreferencesDataStore.kt
│   ├── remote/
│   │   ├── api/
│   │   │   ├── AuthApi.kt
│   │   │   ├── PatientApi.kt
│   │   │   ├── DoctorApi.kt
│   │   │   ├── AppointmentApi.kt
│   │   │   ├── PharmacyApi.kt
│   │   │   └── LabApi.kt
│   │   ├── dto/
│   │   │   ├── request/
│   │   │   └── response/
│   │   ├── interceptors/
│   │   │   ├── AuthInterceptor.kt
│   │   │   └── ErrorInterceptor.kt
│   │   └── network/
│   │       └── NetworkMonitor.kt
│   ├── repository/
│   │   ├── AuthRepositoryImpl.kt
│   │   ├── PatientRepositoryImpl.kt
│   │   ├── DoctorRepositoryImpl.kt
│   │   ├── AppointmentRepositoryImpl.kt
│   │   ├── PharmacyRepositoryImpl.kt
│   │   └── LabRepositoryImpl.kt
│   └── mapper/
│       ├── PatientMapper.kt
│       ├── DoctorMapper.kt
│       ├── AppointmentMapper.kt
│       └── PrescriptionMapper.kt
│
├── domain/
│   ├── model/
│   │   ├── User.kt
│   │   ├── Patient.kt
│   │   ├── Doctor.kt
│   │   ├── Appointment.kt
│   │   ├── Prescription.kt
│   │   ├── LabReport.kt
│   │   ├── Billing.kt
│   │   └── enums/
│   │       ├── UserRole.kt
│   │       ├── AppointmentStatus.kt
│   │       └── PaymentStatus.kt
│   ├── repository/
│   │   ├── AuthRepository.kt
│   │   ├── PatientRepository.kt
│   │   ├── DoctorRepository.kt
│   │   ├── AppointmentRepository.kt
│   │   ├── PharmacyRepository.kt
│   │   └── LabRepository.kt
│   └── usecase/
│       ├── auth/
│       │   ├── LoginUseCase.kt
│       │   ├── LogoutUseCase.kt
│       │   └── ValidateSessionUseCase.kt
│       ├── patient/
│       │   ├── GetPatientDetailsUseCase.kt
│       │   ├── UpdatePatientProfileUseCase.kt
│       │   └── GetMedicalHistoryUseCase.kt
│       ├── appointment/
│       │   ├── BookAppointmentUseCase.kt
│       │   ├── GetAppointmentsUseCase.kt
│       │   └── CancelAppointmentUseCase.kt
│       └── doctor/
│           ├── GetPatientQueueUseCase.kt
│           └── CreatePrescriptionUseCase.kt
│
├── presentation/
│   ├── ui/
│   │   ├── screens/
│   │   │   ├── auth/
│   │   │   │   ├── LoginScreen.kt
│   │   │   │   ├── RegisterScreen.kt
│   │   │   │   └── ForgotPasswordScreen.kt
│   │   │   ├── patient/
│   │   │   │   ├── PatientDashboardScreen.kt
│   │   │   │   ├── AppointmentBookingScreen.kt
│   │   │   │   ├── MedicalRecordsScreen.kt
│   │   │   │   └── PrescriptionScreen.kt
│   │   │   ├── doctor/
│   │   │   │   ├── DoctorDashboardScreen.kt
│   │   │   │   ├── PatientQueueScreen.kt
│   │   │   │   ├── ConsultationScreen.kt
│   │   │   │   └── PrescriptionCreationScreen.kt
│   │   │   ├── admin/
│   │   │   │   ├── AdminDashboardScreen.kt
│   │   │   │   ├── StaffManagementScreen.kt
│   │   │   │   └── AnalyticsScreen.kt
│   │   │   └── common/
│   │   │       ├── SplashScreen.kt
│   │   │       └── ProfileScreen.kt
│   │   ├── components/
│   │   │   ├── common/
│   │   │   │   ├── SmartCareButton.kt
│   │   │   │   ├── SmartCareTextField.kt
│   │   │   │   ├── SmartCareCard.kt
│   │   │   │   ├── LoadingIndicator.kt
│   │   │   │   └── ErrorView.kt
│   │   │   ├── patient/
│   │   │   │   ├── AppointmentCard.kt
│   │   │   │   └── PrescriptionCard.kt
│   │   │   └── doctor/
│   │   │       ├── PatientQueueItem.kt
│   │   │       └── PrescriptionForm.kt
│   │   └── theme/
│   │       ├── Color.kt
│   │       ├── Theme.kt
│   │       ├── Type.kt
│   │       └── Shape.kt
│   ├── viewmodel/
│   │   ├── auth/
│   │   │   └── AuthViewModel.kt
│   │   ├── patient/
│   │   │   ├── PatientDashboardViewModel.kt
│   │   │   └── AppointmentViewModel.kt
│   │   └── doctor/
│   │       ├── DoctorDashboardViewModel.kt
│   │       └── ConsultationViewModel.kt
│   └── navigation/
│       ├── NavGraph.kt
│       ├── Screen.kt
│       └── NavigationExtensions.kt
│
├── di/
│   ├── AppModule.kt
│   ├── DatabaseModule.kt
│   ├── NetworkModule.kt
│   ├── RepositoryModule.kt
│   └── UseCaseModule.kt
│
└── utils/
    ├── Constants.kt
    ├── Resource.kt
    ├── UiState.kt
    ├── extensions/
    │   ├── StringExtensions.kt
    │   ├── DateExtensions.kt
    │   └── FlowExtensions.kt
    ├── validation/
    │   └── ValidationUtils.kt
    └── security/
        ├── EncryptionUtils.kt
        └── BiometricHelper.kt
```

## Module Structure Created ✓

This structure follows Clean Architecture principles with clear separation of concerns:

1. **Data Layer**: Handles all data operations (local & remote)
2. **Domain Layer**: Contains business logic and models
3. **Presentation Layer**: UI components and ViewModels
4. **DI Layer**: Dependency injection modules
5. **Utils**: Shared utilities and extensions

Ready for implementation!
