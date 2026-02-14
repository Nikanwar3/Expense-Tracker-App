# Expense Tracker Android App

A complete, production-ready Android expense tracking application built with modern Android development practices.

## Tech Stack

- **Language**: Kotlin
- **Architecture**: Clean Architecture (Data, Domain, Presentation layers)
- **Pattern**: MVVM (Model-View-ViewModel)
- **Dependency Injection**: Hilt
- **Database**: Room
- **Async**: Coroutines + Flow
- **UI**: Material Design 3 with ViewBinding
- **State Management**: StateFlow (not LiveData)

## Features

✅ Add expenses with title, amount, category, and date  
✅ View all expenses in a RecyclerView  
✅ Delete expenses with swipe or button  
✅ Real-time total amount calculation  
✅ Input validation with error messages  
✅ Error handling using sealed classes  
✅ Dark mode support (automatic)  
✅ Material Design 3 UI  

## Project Structure

```
app/
├── data/
│   ├── local/
│   │   ├── dao/           # Room DAOs
│   │   ├── database/      # Room Database
│   │   └── entity/        # Room Entities
│   └── repository/        # Repository implementations
├── domain/
│   ├── model/             # Domain models
│   ├── repository/        # Repository interfaces
│   └── usecase/           # Use cases
├── presentation/
│   ├── adapter/           # RecyclerView adapters
│   ├── state/             # UI state classes
│   └── viewmodel/         # ViewModels
└── di/                    # Dependency injection modules
```

## Installation

```bash
# Clone the repository
git clone https://github.com/Nikanwar3/Expense-Tracker-App.git

# Navigate to project directory
cd Expense-Tracker-App

# Open in Android Studio
# File -> Open -> Select the project folder
```

## How to Run

1. **Open in Android Studio**:
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to this folder and select it

2. **Sync Gradle**:
   - Android Studio will automatically sync Gradle
   - Wait for the sync to complete

3. **Run the App**:
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon)
   - Select your device/emulator

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 24 or higher
- Gradle 8.2
- JDK 17

## Architecture Highlights

### Clean Architecture Layers

1. **Domain Layer**: Pure Kotlin, no Android dependencies
   - Models: `Expense`, `ExpenseCategory`
   - Repository interfaces
   - Use cases for business logic

2. **Data Layer**: Data sources and repository implementations
   - Room database for local persistence
   - Entity-to-domain model mapping
   - Repository implementation

3. **Presentation Layer**: UI and ViewModels
   - MVVM pattern with StateFlow
   - ViewBinding for type-safe view access
   - RecyclerView with DiffUtil

### Key Design Decisions

- **StateFlow over LiveData**: Modern, coroutine-based state management
- **Sealed Classes**: Type-safe error handling
- **Use Cases**: Single responsibility for business logic
- **Hilt**: Compile-time dependency injection
- **Flow**: Reactive data streams from database

## License

This is a sample project for educational purposes.

## 👤 Author

**Nidhi Kanwar**
- GitHub: [@Nikanwar3](https://github.com/Nikanwar3)
- LinkedIn: [Your Profile](https://linkedin.com/in/YOUR_PROFILE)

## 🙏 Acknowledgments

Built with modern Android development best practices using Jetpack libraries.

---

⭐ If you found this project helpful, please give it a star!

