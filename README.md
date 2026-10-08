# ConnectTag Logging Library (logging-lib-kmp)

[![JitPack](https://jitpack.io/v/connecttag/logging-lib-kmp.svg)](https://jitpack.io/#connecttag/logging-lib-kmp)

مكتبة تسجيل السجلات الموحدة (Logging Facade & AppLog) لتطبيقات Kotlin Multiplatform:
- **Android** (مبنية فوق Timber)
- **Desktop JVM** (مبنية فوق SLF4J / Logback)
- **iOS** (مبنية فوق Apple NSLog المدمج)

---

## 📦 التثبيت والإضافة للمشروع (Installation via JitPack)

### 1. إضافة مستودع JitPack في `settings.gradle.kts`:
```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```

### 2. إضافة التبعية في `build.gradle.kts`:
```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            // For Kotlin Multiplatform:
            implementation("com.github.connecttag.logging-lib-kmp:logging-lib-kmp:1.0.0")
        }
    }
}
```

الحزمة الأساسية للمكتبة: `org.connecttag.lib.logging.*` أو `org.connecttag.lib.core.logging.*`

---

## 🌟 الميزات والاستخدام

### التهيئة في بداية التطبيق:
```kotlin
AppLog.init()
```

### الاستدعاء المباشر في كود الـ commonMain المشترك:
```kotlin
// باستخدام Tag مخصص
AppLog.d("UserScreen", "User logged in successfully")
AppLog.i("Network", "Fetching payload from server")
AppLog.w("Battery", "Battery level is low")
AppLog.e("Payment", "Transaction failed", exception)

// أو باستخدام الـ Tag الافتراضي
AppLog.d("Debug message")
AppLog.e("Something went wrong", throwable)
```
