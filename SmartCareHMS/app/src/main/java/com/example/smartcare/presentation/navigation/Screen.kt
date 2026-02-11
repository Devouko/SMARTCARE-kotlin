package com.example.smartcare.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    
    // Patient Screens
    object PatientDashboard : Screen("patient_dashboard")
    object BookAppointment : Screen("book_appointment")
    object MyAppointments : Screen("my_appointments")
    object MedicalRecords : Screen("medical_records")
    object Prescriptions : Screen("prescriptions")
    object LabReports : Screen("lab_reports")
    object Billing : Screen("billing")
    
    // Doctor Screens
    object DoctorDashboard : Screen("doctor_dashboard")
    object PatientQueue : Screen("patient_queue")
    object Consultation : Screen("consultation/{appointmentId}") {
        fun createRoute(appointmentId: String) = "consultation/$appointmentId"
    }
    
    // Common Screens
    object Profile : Screen("profile")
    object Settings : Screen("settings")
}
