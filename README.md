# LPL Coding Challenge - Comments App

A simple Android app built with **Kotlin**, **Jetpack Compose**, and **Clean Architecture** that
fetches and displays comments from a public API.
Users can also select a local profile image for each comment.

## Features

- **Fetch Comments** from API (`https://jsonplaceholder.typicode.com/posts/1/comments`)
- **Display List of Comments** with name, email, and body
- **Profile Image Picker** – click on the placeholder to select an image from the gallery
- **UI State Management** – loading, success, and error handling using a sealed `UiState` class
- **Clean Architecture Layers**:
    - **Data Layer** – Retrofit API calls, repository implementation
    - **Domain Layer** – models, repository interface, use cases
    - **Presentation Layer** – Jetpack Compose UI, ViewModel with Hilt

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Architecture**: Clean Architecture + MVVM
- **Dependency Injection**: Hilt
- **Networking**: Retrofit + Gson
- **Image Loading**: Coil
- **Coroutines + Flow** for async data handling
- **Unit Testing**: JUnit, MockK, Turbine (for Flow testing)

## Screenshots

| Comments List Screen                                          | Image Picker Screen                                           | Updated Profile Image                                                 |
|---------------------------------------------------------------|---------------------------------------------------------------|-----------------------------------------------------------------------|
| <img src="screenshots/comment-list-screen.png" width="250" /> | <img src="screenshots/image-picker-screen.png" width="250" /> | <img src="screenshots/updated-comment-list-screen.png" width="250" /> |
