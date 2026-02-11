# SmartCare HMS

Hospital Management System built with Kotlin, Jetpack Compose, and Clean Architecture.

## Tech Stack

- **Kotlin** | **Jetpack Compose** | **Material 3**
- **Hilt** | **Room** | **Retrofit** | **Firebase**
- **Coroutines** | **Flow** | **MVVM**

## Features

- Multi-role authentication (Patient, Doctor, Nurse, Pharmacist, Admin)
- Appointment booking and management
- Electronic health records
- Prescription management
- Lab reports
- Billing system

## Setup

1. Clone repository
2. Add `google-services.json` to `app/` directory
3. Sync Gradle
4. Run app

## Requirements

- Android Studio Hedgehog+
- JDK 17
- Min SDK 24 | Target SDK 34

## Build

```bash
./gradlew assembleDebug
```

## Architecture

Clean Architecture with MVVM pattern:
- **Domain**: Models, Use Cases, Repository Interfaces
- **Data**: Room, Retrofit, Repository Implementations
- **Presentation**: Compose UI, ViewModels, Navigation

## License

MIT
