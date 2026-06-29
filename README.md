# 🛒 PROJECT AKHIR UAS PEMROGRAMAN WEB 2
# Aplikasi E-Commerce "ShopEase"

![License](https://img.shields.io/badge/License-MIT-green)
![PHP](https://img.shields.io/badge/PHP-8.x-blue)
![CodeIgniter](https://img.shields.io/badge/CodeIgniter-4-red)
![VueJS](https://img.shields.io/badge/Vue.js-3-brightgreen)
![MySQL](https://img.shields.io/badge/Database-MySQL-orange)

---

# 📖 Deskripsi Project

Project ini merupakan tugas **Ujian Akhir Semester (UAS)** mata kuliah **Pemrograman Web 2** berupa aplikasi **E-Commerce** yang dikembangkan menggunakan framework **CodeIgniter 4** sebagai Backend dan **Vue.js 3** sebagai Frontend.

Konsep aplikasi mengadaptasi sistem marketplace modern seperti **Shopee**, dimana pengguna dapat melihat produk, melakukan pencarian, memasukkan produk ke keranjang, melakukan checkout, serta mengelola transaksi melalui dashboard admin.

Project ini menerapkan konsep **REST API**, **Single Page Application (SPA)**, dan arsitektur **Client-Server** sehingga frontend dan backend dapat berjalan secara terpisah.

---

# 👨‍🎓 Identitas Mahasiswa

| Keterangan | Isi |
|------------|-----|
| **Nama** | Aflah Athallah |
| **NIM** | 312310*** |
| **Kelas** | TI.23.C1 |
| **Mata Kuliah** | Pemrograman Web 2 |
| **Dosen Pengampu** | Agung Nugroho, S.Kom., M.Kom |
| **Universitas** | Universitas Pelita Bangsa |

---

# 🎯 Tujuan Project

Project ini dibuat untuk memenuhi tugas **Ujian Akhir Semester (UAS)** mata kuliah **Pemrograman Web 2**.

Selain itu project ini bertujuan untuk:

- Menerapkan konsep MVC pada CodeIgniter 4
- Menerapkan REST API
- Menghubungkan Frontend VueJS dengan Backend
- Mengimplementasikan CRUD Data
- Mengimplementasikan Authentication
- Mengimplementasikan Manajemen Produk
- Mengimplementasikan Keranjang Belanja
- Mengimplementasikan Checkout
- Mengimplementasikan Dashboard Admin

---

# 🛠️ Teknologi yang Digunakan

## Backend

- PHP 8.x
- CodeIgniter 4
- REST API
- MySQL
- Apache (XAMPP)

## Frontend

- HTML5
- CSS3
- JavaScript
- Vue.js 3
- Axios

## Tools

- Visual Studio Code
- Postman
- Git
- GitHub
- XAMPP

---

# 📂 Struktur Project

```
project-uas-ecommerce/
│
├── app/
├── public/
├── writable/
├── vendor/
├── tests/
├── database/
│
├── frontend/
│   ├── assets/
│   ├── components/
│   ├── views/
│   ├── router/
│   ├── app.js
│   └── index.html
│
├── README.md
└── composer.json
```

---

# ⚙️ Fitur Aplikasi

## 👤 User

- Login
- Register
- Logout
- Edit Profil
- Lihat Produk
- Detail Produk
- Cari Produk
- Filter Produk
- Keranjang Belanja
- Checkout
- Riwayat Pesanan

---

## 👨‍💼 Admin

- Login Admin
- Dashboard
- CRUD Produk
- CRUD Kategori
- CRUD User
- CRUD Pesanan
- Kelola Status Pesanan
- Logout

---

# 📦 Fitur CRUD

| Modul | Create | Read | Update | Delete |
|--------|--------|------|--------|--------|
| Produk | ✅ | ✅ | ✅ | ✅ |
| User | ✅ | ✅ | ✅ | ✅ |
| Kategori | ✅ | ✅ | ✅ | ✅ |
| Pesanan | ✅ | ✅ | ✅ | ✅ |

---

# 🗃️ Database

Database menggunakan **MySQL**.

Contoh tabel:

- users
- produk
- kategori
- cart
- transaksi
- detail_transaksi

---

# 🔄 Alur Sistem

```
User

↓

Login/Register

↓

Home

↓

Cari Produk

↓

Detail Produk

↓

Tambah Keranjang

↓

Checkout

↓

Pembayaran

↓

Pesanan Diproses

↓

Pesanan Selesai
```

---

# 🔗 REST API

## Produk

| Method | Endpoint | Keterangan |
|---------|----------|------------|
| GET | /produk | Menampilkan seluruh produk |
| GET | /produk/{id} | Detail produk |
| POST | /produk | Tambah produk |
| PUT | /produk/{id} | Edit produk |
| DELETE | /produk/{id} | Hapus produk |

---

## User

| Method | Endpoint |
|---------|----------|
| POST | /login |
| POST | /register |
| GET | /user |
| PUT | /user/{id} |

---

## Cart

| Method | Endpoint |
|---------|----------|
| GET | /cart |
| POST | /cart |
| DELETE | /cart/{id} |

---

## Checkout

| Method | Endpoint |
|---------|----------|
| POST | /checkout |

---

# 🚀 Cara Menjalankan Project

## 1 Clone Repository

```bash
git clone https://github.com/username/project-uas-ecommerce.git
```

---

## 2 Masuk Folder

```bash
cd project-uas-ecommerce
```

---

## 3 Install Dependency Backend

```bash
composer install
```

---

## 4 Konfigurasi Environment

Copy file

```
env
```

menjadi

```
.env
```

Kemudian ubah konfigurasi database.

```
database.default.hostname = localhost
database.default.database = ecommerce
database.default.username = root
database.default.password =
database.default.DBDriver = MySQLi
```

---

## 5 Import Database

Import file

```
database/ecommerce.sql
```

ke phpMyAdmin.

---

## 6 Jalankan Backend

```bash
php spark serve
```

Backend berjalan pada

```
http://localhost:8080
```

---

## 7 Jalankan Frontend

Apabila menggunakan Live Server:

```
Klik kanan index.html
Open With Live Server
```

atau

```
http://localhost/frontend
```

---

# 📷 Screenshot Aplikasi

## Halaman Home

```
Tambahkan Screenshot
```

---

## Detail Produk

```
Tambahkan Screenshot
```

---

## Keranjang

```
Tambahkan Screenshot
```

---

## Checkout

```
Tambahkan Screenshot
```

---

## Dashboard Admin

```
Tambahkan Screenshot
```

---

# 📌 Konsep yang Diterapkan

- MVC (Model View Controller)
- REST API
- CRUD
- Authentication
- SPA (Single Page Application)
- Responsive Design
- Session
- Routing
- Axios Request
- JSON Response

---

# 📚 Referensi

- CodeIgniter 4 Documentation
- Vue.js Documentation
- MySQL Documentation
- PHP Documentation
- MDN Web Docs

---

# 👨‍💻 Pengembang

**Nama :** Aflah Athallah

**NIM :** 312310280

**Kelas :** I241D

Universitas Pelita Bangsa

---

# 📄 Lisensi

Project ini dibuat untuk keperluan akademik sebagai tugas **Ujian Akhir Semester (UAS)** Mata Kuliah **Pemrograman Web 2**.

Diperbolehkan digunakan sebagai media pembelajaran dengan tetap mencantumkan sumber.

---

# ⭐ Penutup

Terima kasih kepada dosen pengampu dan Universitas Pelita Bangsa atas bimbingan selama proses pembelajaran Mata Kuliah **Pemrograman Web 2**.

Semoga project ini dapat menjadi implementasi nyata dari materi yang telah dipelajari selama perkuliahan.

---

**© 2026 - Aflah Athallah**
