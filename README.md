# 🤱 ಮಾತೃಸ್ನೇಹ — Matru-Sneh Health

> **A Pocket Pregnancy Guide for Rural Mothers in Karnataka**
> Android App Development using GenAI | Healthcare

[![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Room DB](https://img.shields.io/badge/Database-Room%20DB-4479A1)](https://developer.android.com/training/data-storage/room)
[![WorkManager](https://img.shields.io/badge/Background-WorkManager-FF6F00)](https://developer.android.com/topic/libraries/architecture/workmanager)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-24%20(Android%207.0)-brightgreen)](https://developer.android.com/about/versions/nougat)
[![License](https://img.shields.io/badge/License-MIT-blue)](LICENSE)

---

## 📖 Table of Contents

- [About the Project](#about-the-project)
- [Problem Statement](#problem-statement)
- [Features](#features)
- [Screenshots](#screenshots)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [How to Run](#how-to-run)
- [Architecture](#architecture)
- [Database Schema](#database-schema)
- [Permissions](#permissions)
- [Future Enhancements](#future-enhancements)
- [Author](#author)

---

## 🏥 About the Project

**Matru-Sneh Health** (ಮಾತೃಸ್ನೇಹ) is an offline-first Android application built with **Kotlin** and **GenAI** to support maternal health tracking in rural India. It functions as a digital replacement for the physical Mother-Child Health Card that is often lost in rural areas.

The app provides **bilingual (Kannada + English)** guidance on:
- 👶 Baby kick counting with debounce protection
- 🥗 Daily nutrition tracking for local foods
- ⚠️ Danger sign detection with emergency alerts
- 💉 Checkup & vaccination reminders via WorkManager
- 📊 Weekly baby growth updates powered by AI

Built as a capstone project during a **Full Stack AI Internship at MindMatrix Pvt. Ltd., Bengaluru**.

---

## 🚨 Problem Statement

Maternal health tracking in rural Karnataka relies heavily on physical cards that are often lost. Expectant mothers need a simple way to:
- Track nutritional intake and fetal movement (kick counts)
- Know their next check-up date without high-speed internet
- Recognize danger signs and know when to seek emergency care

---

## ✨ Features

### 👶 Kick Counter
- Large tap button for recording every baby kick
- **Debounce logic (1 second)** prevents accidental double-taps
- Vibration feedback on every recorded kick
- Today's kick count stored in Room DB
- Weekly "Kicks per Hour" data table
- Color-coded status (🟢 ≥10, 🟡 ≥5, 🔴 <5)

### 🥗 Nutrition Tracker
- Daily checklist for 5 local food groups:
  - 🌾 Ragi (Finger Millet)
  - 🥬 Greens (Leafy Vegetables)
  - 🫘 Pulses & Lentils
  - 🥛 Milk & Dairy
  - 🍌 Fruits
- Water intake slider (0–10 glasses)
- Auto-saves daily log to Room DB (insert or replace)

### ⚠️ Danger Signs Alert
- 10 bilingual Kannada–English danger signs
- Two severity levels: **HIGH** (red) and **MEDIUM** (orange)
- Instant evaluation with color-coded alert card
- Emergency helplines: **108** (Emergency) | **104** (Health Helpline)

### 💉 Checkup & Vaccination Tracker
- Add upcoming checkups with DatePickerDialog
- Countdown display: days until next appointment
- Mark checkups as complete / delete
- WorkManager schedules **daily reminder notifications**
- Reminders survive device reboots

### 🏠 Home Dashboard
- Live summary of today's kicks, next checkup, nutrition status
- One-tap navigation to all 4 features
- Bilingual labels throughout

---

## 🛠️ Tech Stack

| Category | Technology |
|---|---|
| Language | Kotlin |
| IDE | Android Studio Hedgehog (2023.1.1+) |
| Min SDK | API 24 — Android 7.0 (Nougat) |
| Target SDK | API 34 — Android 14 |
| Database | Room DB 2.6.1 (SQLite) |
| Background Tasks | WorkManager 2.9.0 |
| UI | Material Components 1.11.0, CardView, RecyclerView |
| Architecture | ViewBinding, Kotlin Coroutines, LiveData |
| Lifecycle | ViewModel KTX 2.7.0, LiveData KTX 2.7.0 |
| Navigation | Navigation Fragment KTX 2.7.6 |
| Build | Gradle 8.0 + Kotlin-KAPT |

---

## 📁 Project Structure

```
MatruSneh/
├── app/
│   ├── build.gradle                         # App-level Gradle config
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/matrusneh/app/
│       │   ├── database/
│       │   │   ├── AppDatabase.kt           # Room singleton database
│       │   │   ├── KickEventDao.kt          # Kick CRUD + weekly query
│       │   │   ├── CheckupDao.kt            # Checkup CRUD + next date query
│       │   │   └── NutritionLogDao.kt       # Nutrition log upsert + read
│       │   ├── model/
│       │   │   ├── KickEvent.kt             # Room entity: kick events
│       │   │   ├── Checkup.kt               # Room entity: checkup appointments
│       │   │   └── NutritionLog.kt          # Room entity: daily nutrition log
│       │   ├── ui/
│       │   │   ├── MainActivity.kt          # Home dashboard
│       │   │   ├── KickCounterActivity.kt   # Kick counter with debounce
│       │   │   ├── NutritionActivity.kt     # Daily food checklist
│       │   │   ├── DangerSignsActivity.kt   # Red-flag health alerts
│       │   │   ├── CheckupActivity.kt       # Appointment scheduler
│       │   │   └── CheckupAdapter.kt        # RecyclerView adapter
│       │   ├── util/
│       │   │   └── DateUtils.kt             # Date helpers (today, weekAgo, daysUntil)
│       │   └── worker/
│       │       ├── VaccinationReminderWorker.kt  # WorkManager daily reminder
│       │       └── AlarmReceiver.kt              # Boot receiver
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml
│           │   ├── activity_kick_counter.xml
│           │   ├── activity_nutrition.xml
│           │   ├── activity_danger_signs.xml
│           │   ├── activity_checkup.xml
│           │   └── item_checkup.xml         # RecyclerView row layout
│           ├── values/
│           │   ├── strings.xml              # Bilingual app strings
│           │   ├── colors.xml               # Brand color palette
│           │   └── themes.xml               # Material theme
│           └── drawable/
│               └── ic_health.xml            # Heart vector icon
├── build.gradle                             # Root Gradle
├── settings.gradle
├── gradle.properties
└── gradle/wrapper/
    └── gradle-wrapper.properties
```

---

## 🚀 Getting Started

### Prerequisites

| Requirement | Version |
|---|---|
| Android Studio | Hedgehog 2023.1.1 or newer |
| JDK | 1.8+ |
| Gradle | 8.0 |
| Android SDK | API 24–34 |
| Kotlin Plugin | 1.9.0+ |

### Clone or Extract

**If using the ZIP:**
1. Download `MatruSneh_Android.zip`
2. Unzip to your preferred directory

**If using Git:**
```bash
git clone https://github.com/your-username/MatruSneh.git
```

---

## ▶️ How to Run

### Step 1 — Open in Android Studio
1. Launch **Android Studio**
2. Click **File → Open**
3. Navigate to the extracted `MatruSneh/` folder
4. Click **OK**

### Step 2 — Sync Gradle
- Wait for Android Studio to finish the **Gradle sync** automatically
- If prompted, click **"Sync Now"** in the yellow banner

### Step 3 — Run the App

**On Emulator:**
1. Open **Device Manager** → Create a Virtual Device (API 24+)
2. Click the ▶️ **Run** button (Shift+F10)

**On Physical Device:**
1. Enable **Developer Options** → **USB Debugging** on your phone
2. Connect via USB
3. Select your device in the toolbar → Click ▶️ **Run**

> ✅ No internet connection required — the app is fully offline-first!

---

## 🏛️ Architecture

```
┌─────────────────────────────────────────────┐
│           UI Layer (Activities + XML)        │
│  MainActivity | KickCounter | Nutrition      │
│  DangerSigns | Checkup | CheckupAdapter      │
└──────────────────┬──────────────────────────┘
                   │ ViewBinding + LiveData
┌──────────────────▼──────────────────────────┐
│         Business Logic Layer                 │
│  DateUtils | Coroutines (Dispatchers.IO)     │
└──────────────────┬──────────────────────────┘
                   │ suspend functions
┌──────────────────▼──────────────────────────┐
│         Room Database (SQLite)               │
│  AppDatabase | KickEventDao                  │
│  CheckupDao  | NutritionLogDao               │
└──────────────────┬──────────────────────────┘
                   │
     ┌─────────────┴──────────────┐
     │                            │
┌────▼──────────┐      ┌──────────▼──────────┐
│  WorkManager  │      │   AlarmReceiver      │
│ (Daily Remind)│      │   (Boot Restart)     │
└───────────────┘      └─────────────────────┘
```

---

## 🗄️ Database Schema

### `kick_events`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-generated |
| `timestamp` | LONG | Epoch milliseconds |
| `date` | TEXT | `yyyy-MM-dd` format |
| `hour` | INTEGER | Hour of day (0–23) |

### `checkups`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-generated |
| `title` | TEXT | Checkup/vaccine name |
| `scheduledDate` | LONG | Epoch milliseconds |
| `isCompleted` | BOOLEAN | Completion status |
| `notes` | TEXT | Optional notes |

### `nutrition_logs`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-generated |
| `date` | TEXT | `yyyy-MM-dd` (unique per day) |
| `ragiEaten` | BOOLEAN | Ragi consumed |
| `greensEaten` | BOOLEAN | Greens consumed |
| `pulsesEaten` | BOOLEAN | Pulses consumed |
| `milkEaten` | BOOLEAN | Milk consumed |
| `fruitsEaten` | BOOLEAN | Fruits consumed |
| `waterGlasses` | INTEGER | Glasses of water (0–10) |

---

## 🔐 Permissions

| Permission | Purpose |
|---|---|
| `POST_NOTIFICATIONS` | Send vaccination/checkup reminders |
| `RECEIVE_BOOT_COMPLETED` | Reschedule WorkManager after device restart |
| `VIBRATE` | Vibration feedback on kick button tap |

---

## 🌟 Key Implementation Details

### Debounce Logic (Kick Counter)
```kotlin
private val DEBOUNCE_MS = 1000L  // 1 second
if (now - lastKickTimestamp < DEBOUNCE_MS) {
    Toast.makeText(this, "Slow down - tap once per kick", Toast.LENGTH_SHORT).show()
    return@setOnClickListener
}
```

### WorkManager Scheduling
```kotlin
val request = PeriodicWorkRequestBuilder<VaccinationReminderWorker>(1, TimeUnit.DAYS)
    .build()
WorkManager.getInstance(context).enqueueUniquePeriodicWork(
    WORK_NAME,
    ExistingPeriodicWorkPolicy.UPDATE,
    request
)
```

### Room DB Singleton
```kotlin
companion object {
    @Volatile private var INSTANCE: AppDatabase? = null
    fun getInstance(context: Context): AppDatabase {
        return INSTANCE ?: synchronized(this) { /* build */ }
    }
}
```

---

## 🔮 Future Enhancements

- [ ] Google Gemini AI integration for weekly Baby Growth updates in Kannada
- [ ] Voice-based kick recording ("Hey Matru, baby kicked!")
- [ ] ASHA worker connectivity module
- [ ] Real-time sync with National HMIS (Health Management Information System)
- [ ] Multi-language support (Hindi, Telugu, Marathi)
- [ ] Pregnancy week calculator with tip cards
- [ ] Export health data as PDF for doctor visits

---

## 🎯 Impact Goals

| Goal | Description |
|---|---|
| 🏥 Reduced MMR | Lowering Maternal Mortality Rate through better monitoring |
| 👶 Healthy Next-Gen | Proper nutrition tracking leads to healthier babies |
| 📱 Health Digitization | Moving vital records to a digital-first format |

---

## 👤 Author

**Balbeer Singh**
- USN: `3GN22CS013`
- Department: Computer Science & Engineering
- College: Guru Nanak Dev Engineering College, Bidar
- University: Visvesvaraya Technological University, Belagavi
- Internship: MindMatrix Pvt. Ltd., Bengaluru (2025–26)

---

## 📞 Emergency Contacts (Built-in)

| Service | Number |
|---|---|
| 🚨 Emergency (Ambulance) | **108** |
| 🏥 Health Helpline | **104** |
| 👩‍⚕️ ASHA Worker | Contact locally |

---

## 📄 License

This project is licensed under the MIT License.

```
MIT License — Copyright (c) 2026 Balbeer Singh
Permission is hereby granted, free of charge, to any person obtaining a copy
of this software to use, copy, modify, merge, publish, distribute without restriction.
```

---

> *"ಮಾತೃಸ್ನೇಹ — ಗ್ರಾಮೀಣ ಮಹಿಳೆಯರಿಗಾಗಿ ಗರ್ಭಾವಸ್ಥೆ ಮಾರ್ಗದರ್ಶಿ"*
> *Matru-Sneh — A Pocket Pregnancy Guide for Rural Women*
