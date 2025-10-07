# Todo Mobile Application

A modern, feature-rich Todo application built with Kotlin for Android, following Material Design principles and MVVM architecture.

## Features

### Core Functionality
- ✅ **Add Todos**: Create new todo items with title and optional description
- ✅ **View Todos**: Display all todos in a clean, scrollable list using RecyclerView
- ✅ **Edit Todos**: Tap on any todo item to edit its title and description
- ✅ **Delete Todos**: Remove unwanted todos with confirmation dialog
- ✅ **Mark Complete**: Toggle completion status with checkboxes
- ✅ **Visual Feedback**: Completed todos show strikethrough text

### UI/UX Features
- 🎨 **Material Design**: Modern UI following Google's Material Design guidelines
- 📱 **Responsive Layout**: Optimized for different screen sizes
- 🔄 **Real-time Updates**: Instant UI updates when data changes
- 📝 **Input Validation**: Prevents empty todos and shows helpful error messages
- 🎯 **Empty State**: Friendly message when no todos exist
- 📅 **Date Display**: Shows creation date for each todo

## Architecture

### MVVM Pattern
- **Model**: `Todo` data class with Room database integration
- **View**: Activities and layouts for user interface
- **ViewModel**: `TodoViewModel` manages UI-related data and business logic

### Components Used
- **Room Database**: Local data persistence
- **LiveData**: Reactive data observation
- **ViewBinding**: Type-safe view references
- **RecyclerView**: Efficient list display
- **Material Components**: Modern UI elements

## Project Structure

```
app/src/main/java/com/example/todo/
├── data/
│   ├── Todo.kt              # Data model
│   ├── TodoDao.kt           # Database access object
│   └── TodoDatabase.kt      # Room database setup
├── repository/
│   └── TodoRepository.kt    # Data repository pattern
├── viewmodel/
│   └── TodoViewModel.kt     # ViewModel for UI logic
├── adapter/
│   └── TodoAdapter.kt       # RecyclerView adapter
└── MainActivity.kt          # Main activity

app/src/main/res/
├── layout/
│   ├── activity_main.xml    # Main screen layout
│   ├── item_todo.xml        # Todo item layout
│   └── dialog_edit_todo.xml # Edit dialog layout
```

## Technical Specifications

### Dependencies
- **Kotlin**: Primary programming language
- **Room**: 2.6.1 - Database ORM
- **RecyclerView**: 1.3.2 - List display
- **Lifecycle**: 2.7.0 - ViewModel and LiveData
- **Material Components**: Modern UI elements
- **Navigation**: 2.7.6 - Fragment navigation support

### Database Schema
```kotlin
@Entity(tableName = "todos")
data class Todo(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
```

## How to Use

### Adding a Todo
1. Enter a title in the "Enter Todo Item" field
2. Optionally add a description
3. Tap the "Add" button
4. The todo will appear in the list below

### Managing Todos
- **Complete**: Tap the checkbox to mark as done
- **Edit**: Tap anywhere on the todo item to edit
- **Delete**: Tap the red delete button and confirm

### Visual Indicators
- ✅ Completed todos show strikethrough text
- 📅 Creation date is displayed for each todo
- 🔴 Delete button with confirmation dialog
- ⚠️ Input validation with error messages

## Installation

1. Clone or download the project
2. Open in Android Studio
3. Sync Gradle files
4. Run on an Android device or emulator (API 24+)

## Requirements

- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 36
- **Compile SDK**: API 36
- **Kotlin**: Latest version
- **Android Studio**: Arctic Fox or newer

## Future Enhancements

Potential features for future versions:
- 🏷️ Categories and tags
- 🔍 Search and filter functionality
- 📊 Statistics and progress tracking
- 🌙 Dark mode support
- ☁️ Cloud synchronization
- 🔔 Reminders and notifications
- 📤 Export/import functionality

## License

This project is open source and available under the MIT License.
