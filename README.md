# Luma Glass

Минималистичное Android-приложение на Kotlin и Jetpack Compose в стиле Liquid Glass.

## Возможности

- Полупрозрачные панели с тонкой обводкой, мягкой тенью и цветными световыми пятнами.
- Светлая/тёмная тема: системная по умолчанию, ручное переключение в шапке.
- Плавная анимация появления карточек, нижней панели деталей и смены моментов.
- Свайп карточки влево/вправо, переключение вкладок касанием, закрытие деталей системной кнопкой Back.
- UI-state хранится во ViewModel; Compose обновляет только затронутые элементы.
- Edge-to-edge отображение, без сторонних изображений и сетевых разрешений.

## Структура

```text
app/src/main/
├── AndroidManifest.xml
└── java/com/example/lumaglass/
    ├── MainActivity.kt
    └── ui/
        ├── GlassHomeScreen.kt
        ├── GlassViewModel.kt
        └── theme/Theme.kt
```

## Сборка локально

Нужны JDK 17, Android SDK platform 35 и Gradle 8.9+ (проект использует Android Gradle Plugin 8.7.3).

```bash
gradle assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`.

Для установки подключённого устройства:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## Сборка APK через GitHub Actions

В репозитории уже настроен workflow `.github/workflows/build-apk.yml`:

1. Создайте пустой репозиторий на GitHub и загрузите туда файлы проекта.
2. Откройте **Actions → Build Android APK → Run workflow** (или отправьте push в `main`/`master`).
3. Скачайте artifact `luma-glass-debug-apk` из завершённого запуска.

Workflow устанавливает JDK 17 и Android SDK 35 и собирает debug APK. Для локальной сборки в этой рабочей среде JDK/SDK не предустановлены.
