# Workmate Recipes App

Technical assignment project built with **Kotlin** and **Jetpack Compose**.  
Implements a modern Android architecture with clean MVVM structure, offline caching, and REST API integration.  
Developed as part of a recruitment test task.

---

## Tech Stack

- **Jetpack Compose (Material 3)**, **Navigation Compose**  
- **Hilt** (Dependency Injection)  
- **Retrofit + OkHttp** (with logging interceptor)  
- **Room** (local database cache)  
- **Paging 3** (recipes list pagination)  
- **Coil** (image loading)

---

## Features

- Home screen with recipe list (image, title, description)  
- Recipe search (offline, from local database)  
- Category filtering  
- Recipe details screen  
- UI state handling: loading, empty, error  
- Offline-first architecture (search and details available without internet)  
- Graceful API error handling (e.g., `HTTP 402` when API key limit is reached)

---

## Setup & Run

1. Get an API key from [Spoonacular](https://spoonacular.com/food-api).  
2. Open the project root and edit `gradle.properties`.  
3. Add the following line:
   ```bash
   SPOONACULAR_API_KEY=YOUR_KEY_HERE
````

4. In Android Studio, run **Sync Project with Gradle Files**.
5. Start the app (**Run → app**) on an emulator or a physical device.

---

## Author

**Bogdan Mitrofanov**
GitHub: [https://github.com/mitrofanovbp](https://github.com/mitrofanovbp)

```
Хочешь, я добавлю туда блок с красивыми **shields.io бейджами** (Kotlin, Jetpack Compose, MVVM, Retrofit, Room) — чтобы README выглядел как у продакшн-разработчиков из GitHub Showcase?
```
