# Workmate Recipes TЗ

Тестовое приложение на Kotlin + Jetpack Compose.

## Стек

- Jetpack Compose (Material3), Navigation-Compose
- Hilt (DI)
- Retrofit + OkHttp (с логгером)
- Room (локальный кэш)
- Paging3 (список рецептов)
- Coil (загрузка картинок)

## Функциональность

- Главный экран со списком рецептов (карточки: картинка, название, описание)
- Поиск по рецептам (офлайн, из локальной БД)
- Фильтрация по категориям
- Экран деталей рецепта
- Обработка состояний: загрузка, пусто, ошибка
- Offline-first: поиск и детали работают без интернета, из Room
- Ошибки API (например `HTTP 402` при исчерпании лимита ключа) отображаются в UI, но приложение
  остаётся рабочим

## Как запустить

1. Получите API-ключ Spoonacular: https://spoonacular.com/food-api
2. В корне проекта откройте файл `gradle.properties`
3. Добавьте строку:

```

SPOONACULAR_API_KEY=ВАШ_КЛЮЧ

```

4. В Android Studio выполните **Sync Project with Gradle Files**
5. Запустите приложение (**Run -> app**) на эмуляторе или устройстве

---

## Автор: Богдан Митрофанов
GitHub: https://github.com/mitrofanovbp

---
