<div align="center">

# 🥧 PIESHOP
### Platform E-Commerce Mobile — Tugas Akhir (UAS)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android%20Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![XML](https://img.shields.io/badge/XML-FF6600?style=for-the-badge&logo=xml&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white)

![Status](https://img.shields.io/badge/Status-Selesai%20✔-brightgreen?style=for-the-badge)
![UAS](https://img.shields.io/badge/UAS-Pemrograman%20Mobile%202-blue?style=for-the-badge)
![Versi](https://img.shields.io/badge/Versi-1.0.0-orange?style=for-the-badge)

<br/>

> **PIESHOP** adalah aplikasi e-commerce Android berbasis Java yang mengadopsi konsep dan alur belanja seperti aplikasi **Shopee** — mulai dari registrasi, pencarian produk, keranjang belanja, pembayaran, hingga pelacakan pesanan secara real-time.

<br/>

---

## 👤 Identitas Mahasiswa

| Field | Detail |
|---|---|
| 👨‍🎓 **Nama** | Aflah Athallah Tamam Kapukong |
| 🪪 **NIM** | 312410280 |
| 🏫 **Kelas** | I241D |
| 📚 **Mata Kuliah** | Pemrograman Mobile 2 |
| 👨‍🏫 **Dosen Pengampu** | Donny Maulana, S.Kom., M.M.S.I. |
| 🏛️ **Jenis Tugas** | Ujian Akhir Semester (UAS) |

---

</div>

## 📋 Daftar Isi

- [Tentang Aplikasi](#-tentang-aplikasi)
- [Fitur Lengkap](#-fitur-lengkap)
- [Alur Aplikasi](#-alur-aplikasi)
- [Teknologi yang Digunakan](#-teknologi-yang-digunakan)
- [Struktur Project](#-struktur-project)
- [Cara Instalasi & Menjalankan](#-cara-instalasi--menjalankan)
- [Screenshot Aplikasi](#-screenshot-aplikasi)
- [Arsitektur Aplikasi](#-arsitektur-aplikasi)
- [Lisensi](#-lisensi)

---

## 🛍️ Tentang Aplikasi

**PIESHOP** adalah aplikasi belanja online (e-commerce) yang dirancang dan dikembangkan sebagai proyek akhir mata kuliah Pemrograman Mobile 2. Aplikasi ini mengadopsi konsep, desain, dan alur pengalaman pengguna yang serupa dengan platform **Shopee**, salah satu e-commerce terbesar di Asia Tenggara.

Aplikasi ini dibangun menggunakan bahasa pemrograman **Java** pada platform **Android** dengan memanfaatkan berbagai layanan **Firebase** sebagai backend.

### 🎯 Tujuan

- Mengimplementasikan konsep e-commerce lengkap dalam aplikasi Android native
- Menerapkan autentikasi pengguna, manajemen data real-time, dan transaksi digital
- Memberikan pengalaman belanja yang intuitif dan menyerupai aplikasi e-commerce profesional

---

## ✨ Fitur Lengkap

### 🔐 Autentikasi & Akun
- [x] Registrasi akun baru (email & password)
- [x] Login dengan email & password
- [x] Login dengan Google Account
- [x] Lupa password / reset password via email
- [x] Manajemen profil pengguna (foto, nama, nomor HP, alamat)
- [x] Verifikasi email pengguna

### 🏠 Halaman Utama (Home)
- [x] Banner promo / flash sale carousel
- [x] Kategori produk (icon grid seperti Shopee)
- [x] Produk pilihan / rekomendasi
- [x] Flash Sale dengan countdown timer
- [x] Section produk terbaru & terlaris
- [x] Pull-to-refresh konten

### 🔍 Pencarian & Eksplorasi
- [x] Search bar dengan autocomplete
- [x] Filter produk (harga, kategori, rating, lokasi)
- [x] Sorting produk (terlaris, termurah, termahal, terbaru)
- [x] Halaman kategori produk
- [x] History pencarian

### 📦 Detail Produk
- [x] Galeri foto produk (swipe/carousel)
- [x] Deskripsi produk lengkap
- [x] Varian produk (warna, ukuran, dll)
- [x] Rating & ulasan pembeli
- [x] Informasi toko & penjual
- [x] Estimasi ongkos kirim
- [x] Tombol Beli Sekarang & Tambah ke Keranjang
- [x] Share produk

### 🛒 Keranjang Belanja
- [x] Tambah/hapus produk dari keranjang
- [x] Update jumlah produk
- [x] Pilih produk yang akan di-checkout
- [x] Ringkasan total belanja

### 💳 Checkout & Pembayaran
- [x] Pilih/tambah alamat pengiriman
- [x] Pilih jasa pengiriman (JNE, J&T, SiCepat, dll)
- [x] Input voucher/kode promo
- [x] Pilih metode pembayaran:
  - Transfer Bank (BCA, BNI, Mandiri)
  - Dompet Digital (GoPay, OVO, Dana)
  - Bayar di tempat (COD)
  - Kartu Kredit/Debit
- [x] Ringkasan pesanan sebelum konfirmasi
- [x] Konfirmasi & pembayaran

### 📬 Pesanan & Tracking
- [x] Riwayat pesanan (semua status)
- [x] Status pesanan: Menunggu Pembayaran → Dikemas → Dikirim → Selesai
- [x] Detail pesanan lengkap
- [x] Nomor resi & tracking pengiriman
- [x] Konfirmasi barang diterima
- [x] Batalkan pesanan

### ⭐ Ulasan & Rating
- [x] Berikan ulasan & bintang setelah transaksi
- [x] Upload foto ulasan
- [x] Lihat ulasan produk dari pembeli lain

### 💬 Chat & Notifikasi
- [x] Live chat dengan penjual
- [x] Notifikasi push (status pesanan, promo, pesan baru)
- [x] Inbox notifikasi dalam aplikasi

### ❤️ Wishlist & Sosial
- [x] Tambah produk ke wishlist / favorit
- [x] Ikuti toko favorit
- [x] Bagikan produk ke media sosial

### 🏪 Halaman Toko
- [x] Profil toko penjual
- [x] Daftar produk dari toko
- [x] Rating & ulasan toko
- [x] Tombol chat dengan penjual

### 👤 Profil & Pengaturan
- [x] Edit profil (nama, foto, nomor HP)
- [x] Manajemen alamat pengiriman
- [x] Pengaturan notifikasi
- [x] Pengaturan keamanan (ubah password)
- [x] Bantuan & pusat layanan
- [x] Keluar (logout)

---

## 🔄 Alur Aplikasi

```
[Splash Screen]
      │
      ▼
[Onboarding (First Launch)]
      │
      ├──── Sudah punya akun ──► [Login]
      │                               │
      └──── Baru? ──► [Register] ─────┘
                                      │
                                      ▼
                              [Home / Beranda]
                                      │
              ┌───────────────────────┼───────────────────────┐
              ▼                       ▼                       ▼
        [Cari Produk]         [Kategori]              [Flash Sale]
              │                       │                       │
              └───────────────────────┴───────────────────────┘
                                      │
                                      ▼
                             [Detail Produk]
                                      │
                    ┌─────────────────┴────────────────┐
                    ▼                                  ▼
             [Keranjang]                      [Beli Sekarang]
                    │                                  │
                    └──────────────┬───────────────────┘
                                   ▼
                              [Checkout]
                                   │
                         ┌─────────┴─────────┐
                         ▼                   ▼
                  [Pilih Alamat]      [Pilih Metode Bayar]
                         │                   │
                         └─────────┬─────────┘
                                   ▼
                         [Konfirmasi Pesanan]
                                   │
                                   ▼
                          [Pembayaran Berhasil]
                                   │
                                   ▼
                    [Tracking Pesanan Real-Time]
                                   │
                                   ▼
                         [Pesanan Diterima]
                                   │
                                   ▼
                         [Beri Ulasan & Rating]
```

---

## 🛠️ Teknologi yang Digunakan

### Bahasa & Platform
| Teknologi | Kegunaan |
|---|---|
| **Java** | Bahasa pemrograman utama |
| **Android SDK** | Platform pengembangan |
| **XML** | Layout & UI |
| **Gradle** | Build system |

### Backend & Database
| Teknologi | Kegunaan |
|---|---|
| **Firebase Authentication** | Login, Register, Reset Password |
| **Firebase Firestore** | Database produk, pesanan, pengguna |
| **Firebase Realtime Database** | Live chat & notifikasi real-time |
| **Firebase Storage** | Penyimpanan foto produk & profil |
| **Firebase Cloud Messaging (FCM)** | Push notification |

### Library Android (Gradle)
| Library | Kegunaan |
|---|---|
| **Glide** | Load & cache gambar |
| **Retrofit + OkHttp** | HTTP client / REST API |
| **RecyclerView** | Daftar produk & pesanan |
| **ViewPager2** | Banner carousel & galeri foto |
| **Material Design Components** | UI/UX modern |
| **CircleImageView** | Foto profil bulat |
| **Shimmer Layout** | Loading skeleton effect |
| **Lottie** | Animasi JSON |
| **MPAndroidChart** | Grafik / statistik |
| **ZXing** | QR Code scanner |

### Tools
| Tool | Kegunaan |
|---|---|
| **Android Studio** | IDE utama |
| **Firebase Console** | Manajemen backend |
| **Postman** | Testing API |
| **GitHub** | Version control |
| **Figma** | Desain UI/UX |

---

## 📁 Struktur Project

```
PIESHOP/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/pieshop/
│   │   │   │   ├── activities/
│   │   │   │   │   ├── SplashActivity.java
│   │   │   │   │   ├── OnboardingActivity.java
│   │   │   │   │   ├── LoginActivity.java
│   │   │   │   │   ├── RegisterActivity.java
│   │   │   │   │   ├── MainActivity.java
│   │   │   │   │   ├── ProductDetailActivity.java
│   │   │   │   │   ├── CartActivity.java
│   │   │   │   │   ├── CheckoutActivity.java
│   │   │   │   │   ├── PaymentActivity.java
│   │   │   │   │   ├── OrderTrackingActivity.java
│   │   │   │   │   ├── ChatActivity.java
│   │   │   │   │   └── ProfileActivity.java
│   │   │   │   ├── fragments/
│   │   │   │   │   ├── HomeFragment.java
│   │   │   │   │   ├── SearchFragment.java
│   │   │   │   │   ├── CartFragment.java
│   │   │   │   │   ├── OrderFragment.java
│   │   │   │   │   └── ProfileFragment.java
│   │   │   │   ├── adapters/
│   │   │   │   │   ├── ProductAdapter.java
│   │   │   │   │   ├── BannerAdapter.java
│   │   │   │   │   ├── CartAdapter.java
│   │   │   │   │   ├── OrderAdapter.java
│   │   │   │   │   ├── ReviewAdapter.java
│   │   │   │   │   └── ChatAdapter.java
│   │   │   │   ├── models/
│   │   │   │   │   ├── User.java
│   │   │   │   │   ├── Product.java
│   │   │   │   │   ├── Category.java
│   │   │   │   │   ├── CartItem.java
│   │   │   │   │   ├── Order.java
│   │   │   │   │   ├── Review.java
│   │   │   │   │   ├── Address.java
│   │   │   │   │   ├── Payment.java
│   │   │   │   │   ├── Chat.java
│   │   │   │   │   └── Notification.java
│   │   │   │   ├── utils/
│   │   │   │   │   ├── FirebaseHelper.java
│   │   │   │   │   ├── SessionManager.java
│   │   │   │   │   ├── FormatHelper.java
│   │   │   │   │   ├── NetworkHelper.java
│   │   │   │   │   └── Constants.java
│   │   │   │   └── services/
│   │   │   │       ├── NotificationService.java
│   │   │   │       └── FirebaseMessagingService.java
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_splash.xml
│   │   │   │   │   ├── activity_login.xml
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── fragment_home.xml
│   │   │   │   │   ├── activity_product_detail.xml
│   │   │   │   │   ├── activity_cart.xml
│   │   │   │   │   ├── activity_checkout.xml
│   │   │   │   │   └── ...
│   │   │   │   ├── drawable/
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   └── menu/
│   │   │   └── AndroidManifest.xml
│   └── build.gradle
├── google-services.json
├── build.gradle
├── settings.gradle
└── README.md
```

---

## 🚀 Cara Instalasi & Menjalankan

### Prasyarat

Pastikan perangkat kamu sudah menginstal:

- ✅ **Android Studio** Hedgehog / Iguana / Jellyfish (terbaru)
- ✅ **JDK 11** atau lebih baru
- ✅ **Android SDK** API Level 24 (Android 7.0) ke atas
- ✅ **Git**
- ✅ Akun **Firebase** (Google)

### Langkah Instalasi

#### 1. Clone Repository

```bash
git clone https://github.com/USERNAME/PIESHOP.git
cd PIESHOP
```

#### 2. Buka di Android Studio

```
File → Open → Pilih folder PIESHOP → OK
```

#### 3. Setup Firebase

1. Buka [Firebase Console](https://console.firebase.google.com/)
2. Buat project baru → nama: `PIESHOP`
3. Tambahkan aplikasi Android dengan package name: `com.pieshop`
4. Download file `google-services.json`
5. Letakkan di folder `app/`
6. Aktifkan layanan berikut di Firebase:
   - Authentication (Email/Password & Google)
   - Firestore Database
   - Realtime Database
   - Storage
   - Cloud Messaging

#### 4. Konfigurasi Firebase Rules

**Firestore Rules:**
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /users/{userId} {
      allow read, write: if request.auth != null && request.auth.uid == userId;
    }
    match /products/{productId} {
      allow read: if true;
      allow write: if request.auth != null;
    }
    match /orders/{orderId} {
      allow read, write: if request.auth != null;
    }
  }
}
```

#### 5. Sinkronisasi Gradle

```
File → Sync Project with Gradle Files
```

Atau klik tombol **🔄 Sync Now** yang muncul di banner atas.

#### 6. Jalankan Aplikasi

- **Emulator:** Buat AVD di AVD Manager → klik ▶️ Run
- **Perangkat fisik:** Aktifkan USB Debugging → colokkan HP → klik ▶️ Run

---

## 📱 Screenshot Aplikasi

<div align="center">

| Splash & Onboarding | Login & Register | Home |
|:---:|:---:|:---:|
| *(screenshot)* | *(screenshot)* | *(screenshot)* |

| Detail Produk | Keranjang | Checkout |
|:---:|:---:|:---:|
| *(screenshot)* | *(screenshot)* | *(screenshot)* |

| Pembayaran | Tracking Pesanan | Profil |
|:---:|:---:|:---:|
| *(screenshot)* | *(screenshot)* | *(screenshot)* |

</div>

> 📌 *Ganti tabel di atas dengan screenshot nyata dari aplikasi kamu menggunakan format `![nama](path/ke/gambar.png)`*

---

## 🏗️ Arsitektur Aplikasi

Aplikasi ini menggunakan pola arsitektur **MVC (Model-View-Controller)**:

```
┌─────────────────────────────────────────────┐
│                   VIEW                       │
│     (Activities, Fragments, XML Layouts)     │
└──────────────────┬──────────────────────────┘
                   │
                   ▼
┌─────────────────────────────────────────────┐
│                CONTROLLER                    │
│         (Adapters, Utils, Helpers)           │
└──────────────────┬──────────────────────────┘
                   │
                   ▼
┌─────────────────────────────────────────────┐
│                  MODEL                       │
│    (Java Classes: User, Product, Order...)   │
└──────────────────┬──────────────────────────┘
                   │
                   ▼
┌─────────────────────────────────────────────┐
│               FIREBASE BACKEND               │
│   Auth │ Firestore │ Storage │ FCM │ RTDB   │
└─────────────────────────────────────────────┘
```

---

## 📦 Dependencies (build.gradle)

```groovy
dependencies {
    // Android Core
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.11.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.recyclerview:recyclerview:1.3.2'
    implementation 'androidx.viewpager2:viewpager2:1.0.0'
    implementation 'androidx.swiperefreshlayout:swiperefreshlayout:1.1.0'

    // Firebase
    implementation platform('com.google.firebase:firebase-bom:32.7.0')
    implementation 'com.google.firebase:firebase-auth'
    implementation 'com.google.firebase:firebase-firestore'
    implementation 'com.google.firebase:firebase-database'
    implementation 'com.google.firebase:firebase-storage'
    implementation 'com.google.firebase:firebase-messaging'
    implementation 'com.google.android.gms:play-services-auth:21.0.0'

    // Image Loading
    implementation 'com.github.bumptech.glide:glide:4.16.0'
    annotationProcessor 'com.github.bumptech.glide:compiler:4.16.0'

    // Networking
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
    implementation 'com.squareup.okhttp3:okhttp:4.12.0'

    // UI Components
    implementation 'de.hdodenhof:circleimageview:3.1.0'
    implementation 'com.facebook.shimmer:shimmer:0.5.0'
    implementation 'com.airbnb.android:lottie:6.3.0'
}
```

---

## 🤝 Kontribusi

Project ini merupakan tugas akhir (UAS) dan bersifat individual. Namun, jika ada masukan atau saran, silakan hubungi melalui:

- 📧 Email: *(email kamu)*
- 💼 GitHub: *(username GitHub kamu)*

---

## 📄 Lisensi

```
Copyright © 2024 Aflah Athallah Tamam Kapukong — NIM 312410280

Project ini dibuat untuk keperluan akademis sebagai tugas akhir (UAS)
mata kuliah Pemrograman Mobile 2.
Universitas/Institusi Pendidikan — Kelas I241D
```

---

<div align="center">

### ⭐ Dibuat dengan ❤️ oleh Aflah Athallah Tamam Kapukong

**NIM: 312410280 | Kelas: I241D | Pemrograman Mobile 2**

Dosen Pengampu: **Donny Maulana, S.Kom., M.M.S.I.**

<br/>

![Made with Java](https://img.shields.io/badge/Made%20with-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Platform Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Firebase](https://img.shields.io/badge/Backend-Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)

</div>
