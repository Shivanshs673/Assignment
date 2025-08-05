# PropVivo Android Application

A comprehensive Task and Attendance Management System built with modern Android development practices.

## 🎯 Features

### Core Features
- **User Authentication**: Secure login with JWT tokens
- **Role-based Access**: Employee and Superior roles with different permissions
- **Task Management**: Create, view, update, and delete tasks
- **Time Tracking**: Start, pause, resume, and stop timers for tasks
- **8-Hour Compliance**: Automatic tracking of work hours and compliance status
- **Task Queries**: Raise and manage queries for task clarifications
- **Reports**: Generate attendance and break logs reports

### Technical Features
- **Modern Architecture**: Clean Architecture with MVVM pattern
- **Jetpack Compose**: Modern declarative UI framework
- **Dependency Injection**: Hilt for dependency management
- **Networking**: Retrofit for API communication
- **Local Storage**: Room database and DataStore for local caching
- **Navigation**: Jetpack Navigation with Compose
- **Material 3**: Latest Material Design components

## 🏗️ Architecture

The application follows Clean Architecture principles with the following layers:

```
┌─────────────────────────────────────┐
│              UI Layer               │
│  (Compose UI + ViewModels)         │
├─────────────────────────────────────┤
│           Domain Layer              │
│  (Use Cases + Repository Interfaces)│
├─────────────────────────────────────┤
│         Data Layer                  │
│  (Repository Impl + API + Local)   │
├─────────────────────────────────────┤
│         Infrastructure              │
│  (Network + Database + DI)         │
└─────────────────────────────────────┘
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK 24+ (API Level 24)
- Kotlin 2.0.21+
- JDK 11+

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd PropVivo_App
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the PropVivo_App folder and select it

3. **Configure Backend**
   - Ensure the PropVivo backend is running on `http://localhost:5000`
   - For Android emulator, the backend URL is configured as `http://10.0.2.2:5000`

4. **Build and Run**
   - Sync the project with Gradle files
   - Build the project (Build > Make Project)
   - Run on an emulator or physical device

### Demo Credentials

The application comes with pre-configured demo users:

**Employee Account:**
- Email: `alice.developer@propvivo.com`
- Password: `password`

**Manager Account:**
- Email: `john.manager@propvivo.com`
- Password: `password`

## 📱 Screens and Navigation

### Authentication
- **Login Screen**: Email/password authentication with demo credentials

### Main Navigation
- **Dashboard**: Overview with role-specific content
- **Tasks**: View and manage assigned tasks
- **Time Tracking**: Timer controls and work hours
- **Queries**: Task-related questions and clarifications
- **Reports**: Attendance and compliance reports
- **Profile**: User profile and settings

### Task Management
- **Task List**: View all assigned tasks with filtering
- **Task Details**: Detailed view of individual tasks
- **Create Task**: Add new tasks (self-assigned)
- **Edit Task**: Modify existing task details

### Time Tracking
- **Timer Screen**: Start/stop/pause/resume timer
- **Work Hours**: Track daily work hours
- **Compliance**: Monitor 8-hour work rule compliance

## 🔧 Configuration

### Network Configuration
The app is configured to connect to the backend at:
- **Development**: `http://10.0.2.2:5000` (Android Emulator)
- **Production**: Update `NetworkModule.kt` with your production URL

### Permissions
The app requires the following permissions:
- `INTERNET`: For API communication
- `CAMERA`: For query attachments
- `READ_EXTERNAL_STORAGE`: For file uploads
- `USE_BIOMETRIC`: For biometric authentication
- `POST_NOTIFICATIONS`: For push notifications

## 🛠️ Development

### Project Structure
```
app/src/main/java/com/propvivo/app/
├── data/
│   ├── model/           # Data models
│   ├── remote/          # API service and network layer
│   └── repository/      # Repository implementations
├── domain/
│   └── repository/      # Repository interfaces
├── ui/
│   ├── components/      # Reusable UI components
│   ├── screens/         # Screen composables
│   ├── state/           # UI state models
│   ├── theme/           # App theme and styling
│   ├── viewmodel/       # ViewModels
│   └── navigation/      # Navigation components
└── di/                  # Dependency injection modules
```

### Key Technologies
- **Jetpack Compose**: Modern UI toolkit
- **Hilt**: Dependency injection
- **Retrofit**: HTTP client for API calls
- **Room**: Local database
- **DataStore**: Key-value storage
- **Navigation Compose**: Navigation framework
- **Material 3**: Design system

### Building for Production
1. Update the backend URL in `NetworkModule.kt`
2. Configure signing keys in `build.gradle.kts`
3. Update version code and name
4. Build release APK or AAB

## 📊 Features Status

| Feature | Status | Notes |
|---------|--------|-------|
| Authentication | ✅ Complete | JWT-based with secure storage |
| Dashboard | ✅ Complete | Role-based views |
| Task Management | ✅ Complete | CRUD operations |
| Time Tracking | ✅ Complete | Timer with compliance |
| Task Queries | 🔄 Partial | Basic structure ready |
| Reports | 🔄 Partial | Placeholder screens |
| File Upload | 🔄 Partial | Basic structure ready |
| Notifications | ⏳ Planned | Future enhancement |
| Biometric Auth | ⏳ Planned | Future enhancement |

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is part of the PropVivo Task and Attendance Management System.

## 🆘 Support

For support and questions:
- Check the backend documentation
- Review the API endpoints
- Contact the development team

---

**Note**: This Android application is designed to work with the PropVivo backend API. Ensure the backend is running and properly configured before testing the mobile application. 