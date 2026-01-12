# Praktikum MP #7 – Menerapkan Desain UI Modern

## 📱 Deskripsi Proyek

Proyek ini merupakan **Praktikum Mobile Programming Week 7** dengan fokus pada **penerapan desain UI modern** menggunakan **Material Design 3 (MD3)** pada aplikasi Android berbasis **Kotlin + Jetpack Compose**. Aplikasi yang dibangun mengedepankan konsistensi desain, reusable components, serta pengalaman pengguna (UX) yang profesional melalui penerapan theme, typography, shape, dan color system.

---

## 🎯 Tujuan Praktikum

Berdasarkan modul praktikum #7, tujuan utama dari proyek ini adalah:

* Memahami prinsip **Material Design 3 (MD3)**.
* Mengimplementasikan **ColorScheme**, **Typography**, dan **Shape** secara konsisten.
* Membuat **theme dan style** yang modular serta reusable.
* Menggunakan komponen Material 3 (Button, Card, TextField, AppBar).
* Menerapkan **Light Mode & Dark Mode**.
* Melakukan **UI refinement** agar aplikasi terlihat modern dan profesional.

---

## 🧩 Fitur & Implementasi

### 1. Design System

* Custom **Color Palette** (Primary, Secondary, Tertiary, Error, Neutral)
* Custom **Typography** (Display, Headline, Title, Body, Label)
* Custom **Shape** dengan rounded corner khas MD3
* Theme terpusat menggunakan `P7ModernUiTheme`

### 2. Reusable UI Components

* Primary Button & Secondary Outline Button
* AppTextField
* AppCard
* SectionHeader
* AppTopBar

### 3. Modern Screens

* Login Screen modern (Material 3)
* Create Account Screen
* Home / Dashboard Screen
* Security Details Screen
* Settings Screen

### 4. Mode Tampilan

* Light Mode
* Dark Mode
* Dynamic Color (opsional, mengikuti sistem)

---

## 🛠️ Teknologi yang Digunakan

* **Kotlin**
* **Android Studio Narwhal (2025.1.1)**
* **Jetpack Compose**
* **Material Design 3**
* **Navigation Compose**
* **ViewModel & Lifecycle**

---

## ⚙️ Konfigurasi Project

* **Min SDK** : 24
* **Target SDK** : 34
* **Compile SDK** : 34
* **JDK** : 17

---

## 📁 Struktur Project (Ringkas)

```
app/
 ├── ui/
 │   ├── theme/
 │   │   ├── Color.kt
 │   │   ├── Type.kt
 │   │   ├── Shape.kt
 │   │   └── Theme.kt
 │   ├── components/
 │   │   ├── AppButton.kt
 │   │   ├── AppTextField.kt
 │   │   ├── AppCard.kt
 │   │   ├── SectionHeader.kt
 │   │   └── TopBar.kt
 │   ├── screens/
 │   │   ├── LoginScreen.kt
 │   │   ├── CreateAccountScreen.kt
 │   │   ├── HomeScreen.kt
 │   │   ├── SecurityDetailsScreen.kt
 │   │   └── SettingsScreen.kt
 └── MainActivity.kt
```

---

## ▶️ Cara Menjalankan Aplikasi

1. Buka project di **Android Studio**.
2. Pastikan **Gradle Sync** berhasil tanpa error.
3. Jalankan aplikasi di emulator atau device fisik.
4. Uji Light Mode dan Dark Mode.

---

## ✅ Checklist Hasil Akhir

* [x] Theme Material 3 terpasang global
* [x] Tidak ada warna hardcode di screen
* [x] Typography & shape konsisten
* [x] Komponen reusable digunakan
* [x] UI modern, rapi, dan responsif
* [x] Aplikasi berjalan tanpa crash

---

## 👤 Informasi Akademik
* **Nama** : An Nisa Putri Cendana
* **NIM**  : 230104040120
* **Kelas**: TI23A
* **Mata Kuliah** : Mobile Programming
* **Modul** : Praktikum #7 – Menerapkan Desain UI Modern
* **Dosen Pengampu** : Muhayat, M.IT

---

✨ *Modern UI with Material Design 3 – Jetpack Compose*
