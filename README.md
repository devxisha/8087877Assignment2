# 8087877Assignment2 - Android Application

## Project Overview

This Android application demonstrates proficiency in API integration, user interface design, and Android development best practices. The app consists of three main screens: Login, Dashboard, and Details, interacting with the 'nit3213api' to authenticate users and retrieve data.

## Features

### 1. Login Screen
- User interface for login with username and password fields
- Location selection (Footscray, Sydney, or BR)
- Student's first name as username and student ID as password
- POST request to appropriate auth endpoint based on location
- Error handling and display for unsuccessful login attempts
- Navigation to Dashboard screen upon successful login

### 2. Dashboard Screen
- RecyclerView displaying list of entities from dashboard endpoint
- Uses 'keypass' from login response for GET request
- Each item shows entity summary (excluding description)
- Click functionality to navigate to Details screen
- Loading states and error handling

### 3. Details Screen
- Displays complete entity information including description
- User-friendly layout for clear information presentation
- Back navigation to Dashboard

## Technical Implementation

### Architecture
- **MVVM Pattern**: Clean separation of concerns with ViewModels
- **Dependency Injection**: Hilt for managing dependencies
- **Repository Pattern**: Centralized data access layer
- **Navigation Component**: Type-safe navigation between screens

### Technologies Used
- **Kotlin**: Primary programming language
- **Jetpack Compose**: Modern UI toolkit
- **Hilt**: Dependency injection framework
- **Retrofit**: HTTP client for API calls
- **Gson**: JSON serialization/deserialization
- **Navigation Compose**: Navigation between screens
- **Coroutines**: Asynchronous programming
- **Material Design 3**: Modern UI components

### API Integration
- **Base URL**: `https://nit3213api.onrender.com/`
- **Authentication Endpoints**:
  - `/footscray/auth` (POST)
  - `/sydney/auth` (POST)
  - `/br/auth` (POST)
- **Dashboard Endpoint**: `/dashboard/{keypass}` (GET)

## Project Structure

```
app/src/main/java/com/a8087877assignment2/
├── data/
│   ├── api/
│   │   └── ApiService.kt
│   ├── model/
│   │   ├── Entity.kt
│   │   ├── LoginRequest.kt
│   │   ├── LoginResponse.kt
│   │   └── DashboardResponse.kt
│   └── repository/
│       └── AuthRepository.kt
├── di/
│   └── NetworkModule.kt
├── navigation/
│   └── AppNavigation.kt
├── ui/
│   ├── screen/
│   │   ├── LoginScreen.kt
│   │   ├── DashboardScreen.kt
│   │   └── DetailsScreen.kt
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   └── viewmodel/
│       ├── LoginViewModel.kt
│       ├── DashboardViewModel.kt
│       └── DetailsViewModel.kt
├── AssignmentApplication.kt
└── MainActivity.kt
```

## Build Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 11 or later
- Android SDK API 24 or later
- Internet connection for API calls

### Setup Steps

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd 8087877Assignment2
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory and select it

3. **Sync Project**
   - Android Studio will automatically sync the project
   - Wait for Gradle sync to complete
   - Ensure all dependencies are downloaded

4. **Build the Project**
   ```bash
   ./gradlew build
   ```

5. **Run the Application**
   - Connect an Android device or start an emulator
   - Click the "Run" button in Android Studio
   - Or use the command line:
     ```bash
     ./gradlew installDebug
     ```

### Testing

#### Unit Tests
Run unit tests using:
```bash
./gradlew test
```

#### Instrumented Tests
Run instrumented tests using:
```bash
./gradlew connectedAndroidTest
```

## Usage Instructions

1. **Login**
   - Enter your first name as username
   - Enter your student ID (without 's') as password
   - Select your location (Footscray, Sydney, or BR)
   - Tap "Login"

2. **Dashboard**
   - View the list of entities
   - Tap on any entity to view details

3. **Details**
   - View complete entity information
   - Use the back button to return to dashboard

## API Configuration

The app is configured to work with the NIT3213 API:
- **Base URL**: `https://nit3213api.onrender.com/`
- **Authentication**: POST request with username and password
- **Data Retrieval**: GET request with keypass from login response

## Dependencies

### Core Dependencies
- `androidx.core:core-ktx:1.10.1`
- `androidx.lifecycle:lifecycle-runtime-ktx:2.6.1`
- `androidx.activity:activity-compose:1.8.0`

### Compose Dependencies
- `androidx.compose:compose-bom:2024.09.00`
- `androidx.compose.ui:ui`
- `androidx.compose.material3:material3`
- `androidx.navigation:navigation-compose:2.7.6`

### Dependency Injection
- `com.google.dagger:hilt-android:2.48`
- `androidx.hilt:hilt-navigation-compose:1.1.0`

### Network
- `com.squareup.retrofit2:retrofit:2.9.0`
- `com.squareup.retrofit2:converter-gson:2.9.0`
- `com.squareup.okhttp3:okhttp:4.12.0`
- `com.google.code.gson:gson:2.10.1`

### Testing
- `junit:junit:4.13.2`
- `io.mockk:mockk:1.13.8`
- `org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3`

## Troubleshooting

### Common Issues

1. **Build Errors**
   - Ensure all dependencies are properly synced
   - Clean and rebuild the project
   - Check for any missing dependencies

2. **API Connection Issues**
   - Verify internet connection
   - Check if the API server is accessible
   - Review network security configuration

3. **Navigation Issues**
   - Ensure proper navigation setup
   - Check for correct route definitions
   - Verify argument passing

---

**Student ID**: 8087877  
**Assignment**: 2  
**Course**: NIT3213 Android Application Development

