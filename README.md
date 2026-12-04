# LockLab

A professional Android screen-lock security education and analysis application.

## Architecture
- **Language**: Kotlin
- **UI**: Jetpack Compose (Material 3)
- **Architecture**: MVVM + Clean Architecture
- **DI**: Hilt
- **Storage**: Room
- **Async**: Coroutines & Flow
- **Navigation**: Navigation Compose

## Project Structure
- `core`: Common resources and utilities
- `data`: Repositories, Room databases, data sources
- `domain`: Use cases, models, interfaces
- `di`: Hilt modules
- `navigation`: Navigation graphs
- `ui`: Global UI components
- `features`: Feature-specific modules (dashboard, pattern, pin, etc.)
