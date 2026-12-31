# Veter VPN - Инструкция по сборке и публикации

## Локальная сборка APK

### Требования
- JDK 17+
- Android SDK (API 34)
- Android NDK (r21e+)
- Gradle 8.2+

### Шаги

1. **Клонирование репозитория**
```bash
git clone https://github.com/yourusername/VeterVPN.git
cd VeterVPN
```

2. **Установка зависимостей**
```bash
# Убедитесь, что ANDROID_HOME настроен
echo $ANDROID_HOME
```

3. **Сборка Debug APK**
```bash
./gradlew assembleDebug
```
APK будет в: `app/build/outputs/apk/debug/app-debug.apk`

4. **Сборка Release APK**
```bash
./gradlew assembleRelease
```
APK будет в: `app/build/outputs/apk/release/app-release.apk`

## Публикация на GitHub

### Шаг 1: Создание репозитория на GitHub

1. Перейдите на https://github.com/new
2. Название репозитория: `VeterVPN`
3. Описание: `Veter VPN - DPI bypass Android app based on ByeDPI`
4. Сделайте репозиторий Public
5. Нажмите "Create repository"

### Шаг 2: Загрузка кода на GitHub

```bash
cd "c:/Users/werch/Desktop/Veter VPN"
git init
git add .
git commit -m "Initial commit - Veter VPN Android app"
git branch -M main
git remote add origin https://github.com/yourusername/VeterVPN.git
git push -u origin main
```

**Замените `yourusername` на ваш никнейм GitHub**

### Шаг 3: Автоматическая сборка через GitHub Actions

После пуша в ветку `main`, GitHub Actions автоматически соберёт APK.

1. Перейдите на https://github.com/yourusername/VeterVPN/actions
2. Дождитесь завершения сборки (около 5-10 минут)
3. Скачайте APK из раздела Artifacts

### Шаг 4: Создание Release с APK

1. Перейдите на https://github.com/yourusername/VeterVPN/releases
2. Нажмите "Create a new release"
3. Tag version: `v1.0.0`
4. Release title: `Veter VPN v1.0.0`
5. Description:
```
## Veter VPN v1.0.0

Первый релиз Veter VPN - приложение для обхода DPI-блокировок.

### Особенности:
- Локальный DPI bypass на базе ByeDPI
- Без сторонних серверов
- Поддержка Android 7.0+
- Красивый зимний интерфейс
- Пресеты DPI стратегий

### Установка:
Скачайте VeterVPN-universal.apk и установите на устройство.
```
6. Нажмите "Publish release"

После публикации релиза, GitHub Actions автоматически прикрепит `VeterVPN-universal.apk` к релизу.

## Подписание APK (опционально)

Для подписания Release APK своим ключом:

1. **Создайте keystore**
```bash
keytool -genkey -v -keystore veter-vpn.keystore -alias veter -keyalg RSA -keysize 2048 -validity 10000
```

2. **Добавьте в `app/build.gradle.kts`**
```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("veter-vpn.keystore")
            storePassword = "your_password"
            keyAlias = "veter"
            keyPassword = "your_password"
        }
    }
    
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            // ...
        }
    }
}
```

3. **Для GitHub Actions** добавьте секреты:
- `KEYSTORE_FILE` (base64 encoded keystore)
- `KEYSTORE_PASSWORD`
- `KEY_ALIAS`
- `KEY_PASSWORD`

## Устранение проблем

### Ошибка: NDK not found
```bash
# Установите NDK через Android Studio
# Tools > SDK Manager > SDK Tools > NDK (Side by side)
```

### Ошибка: SDK not found
```bash
# Настройте ANDROID_HOME
export ANDROID_HOME=/path/to/android/sdk
export PATH=$PATH:$ANDROID_HOME/tools
export PATH=$PATH:$ANDROID_HOME/platform-tools
```

### Ошибка: License not accepted
```bash
# Примите лицензии
yes | sdkmanager --licenses
```

## Структура проекта

```
VeterVPN/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── cpp/           # Native code (ciadpi, tun2socks)
│   │   │   ├── java/          # Kotlin code
│   │   │   │   ├── com/vetervpn/app/
│   │   │   │   │   ├── jni/   # JNI bindings
│   │   │   │   │   ├── service/ # VPN Service
│   │   │   │   │   ├── ui/    # Compose UI
│   │   │   │   │   └── viewmodel/
│   │   │   └── res/           # Resources
│   │   └── build.gradle.kts
│   └── build.gradle.kts
├── .github/workflows/
│   └── build.yml              # CI/CD
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## Лицензия

MIT License - используйте свободно
