# 🎯 Smart Hardware Picker - Laptop Recommendation System

Aplikasi web untuk menemukan rekomendasi laptop terbaik berdasarkan kategori kebutuhan dan budget. Dibangun dengan **Spring Boot** dan **Java 17**.

---

## 📋 Daftar Isi
- [Fitur Utama](#fitur-utama)
- [Persyaratan Sistem](#persyaratan-sistem)
- [Instalasi](#instalasi)
- [Menjalankan Aplikasi](#menjalankan-aplikasi)
- [Struktur Proyek](#struktur-proyek)
- [Teknologi yang Digunakan](#teknologi-yang-digunakan)
- [Database](#database)

---

## ✨ Fitur Utama

✅ **Filter Laptop Berdasarkan Kategori**
- Kuliah / Kerja Standar
- Gaming

✅ **Filter Berdasarkan Budget**
- Input maksimal budget yang user inginkan

✅ **Hasil Rekomendasi Terurut**
- Laptop diurutkan dari termurah ke termahal
- Menampilkan nama, harga, spesifikasi, kelebihan, kekurangan, dan rating

✅ **UI Modern & Responsif**
- Design glassmorphism dengan gradient
- Animasi smooth
- Mobile-friendly

---

## 🔧 Persyaratan Sistem

- **Java**: JDK 17 atau lebih tinggi
- **Maven**: 3.6 atau lebih tinggi
- **MySQL**: 5.7 atau lebih tinggi
- **Browser**: Chrome, Firefox, Edge, Safari (terbaru)

---

## 📦 Instalasi

### 1. Clone atau Download Proyek
```bash
cd TubesHardwarePicker/tubeshardwarepicker
```

### 2. Konfigurasi Database MySQL
Buat database baru:
```sql
CREATE DATABASE hardware_picker;
```

### 3. Update `application.properties`
Edit file `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hardware_picker?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

server.port=8080
```

---

## 🚀 Menjalankan Aplikasi

### Di Windows (Command Prompt):
```bash
mvnw.cmd spring-boot:run -DskipTests
```

### Di Windows (PowerShell):
```bash
.\mvnw.cmd spring-boot:run -DskipTests
```

### Di Linux/Mac:
```bash
./mvnw spring-boot:run -DskipTests
```

### Atau dengan Maven langsung:
```bash
mvn clean install
mvn spring-boot:run
```

---

## 🌐 Akses Aplikasi

Setelah server berjalan, akses:
- **Home Page**: http://localhost:8080/
- **Halaman Rekomendasi**: http://localhost:8080/rekomendasi?kategori=Kuliah%20/%20Kerja%20Standar&budget=8000000

---

## 📁 Struktur Proyek

```
tubeshardwarepicker/
├── src/
│   ├── main/
│   │   ├── java/com/picker/tubeshardwarepicker/
│   │   │   ├── Laptop.java                 # Entity model
│   │   │   ├── LaptopRepository.java       # Database repository
│   │   │   ├── LaptopController.java       # Controller untuk routing
│   │   │   ├── DataInitializer.java        # Inisialisasi sample data
│   │   │   └── TubeshardwarepickerApplication.java  # Main app
│   │   └── resources/
│   │       ├── application.properties      # Config database
│   │       ├── static/                     # File statis (jika ada)
│   │       └── templates/
│   │           ├── index.html              # Halaman home
│   │           └── hasil.html              # Halaman hasil rekomendasi
│   └── test/
│       └── java/.../TubeshardwarepickerApplicationTests.java
├── pom.xml                                 # Maven dependencies
├── mvnw & mvnw.cmd                         # Maven Wrapper
└── README.md                               # Dokumentasi ini
```

---

## 🛠 Teknologi yang Digunakan

| Teknologi | Versi | Fungsi |
|-----------|-------|--------|
| **Spring Boot** | 4.1.0 | Framework aplikasi web |
| **Java** | 17 | Bahasa pemrograman |
| **Maven** | - | Build automation |
| **MySQL** | 5.7+ | Database |
| **Spring Data JPA** | - | ORM mapping |
| **Thymeleaf** | - | Template engine |
| **Bootstrap 5** | 5.3.0 | CSS framework |
| **FontAwesome** | 6.4.0 | Icon library |

---

## 🗄 Database

### Schema: `laptop` table

| Kolom | Tipe | Keterangan |
|-------|------|-----------|
| `id` | BIGINT | Primary Key (Auto Increment) |
| `nama` | VARCHAR(255) | Nama laptop |
| `kategori` | VARCHAR(255) | Kategori (Kuliah/Kerja atau Gaming) |
| `harga` | BIGINT | Harga dalam Rupiah |
| `spesifikasi` | VARCHAR(500) | Spesifikasi teknis |
| `kelebihan` | VARCHAR(500) | Kelebihan produk |
| `kekurangan` | VARCHAR(500) | Kekurangan produk |
| `rating` | DOUBLE | Rating (0-5) |

### Sample Data
Database otomatis diisi dengan 10 laptop sample saat aplikasi pertama kali run:
- 6 laptop kategori "Kuliah / Kerja Standar" (Rp 5.5M - Rp 8.2M)
- 4 laptop kategori "Gaming" (Rp 15M - Rp 22M)

---

## 📝 Endpoints API

### 1. Home Page
**GET** `/`
- Menampilkan halaman pencarian laptop

### 2. Rekomendasi Laptop
**GET** `/rekomendasi`
- Query Parameters:
  - `kategori` (default: "Kuliah / Kerja Standar")
  - `budget` (default: "0")
- Response: Halaman HTML dengan daftar laptop yang sesuai

---

## 🔍 Fitur Filter & Sorting

- **Filter**: Laptop disaring berdasarkan kategori yang sama DAN harga ≤ budget
- **Sorting**: Bubble sort dari harga termurah ke termahal
- **Performa**: Cocok untuk dataset kecil-menengah

---

## 🎨 UI/UX Features

- **Glassmorphism Design**: Background blur dengan transparansi
- **Gradient Text**: Typography dengan gradient color
- **Smooth Animations**: Fade-in dan slide-up effects
- **Hover Effects**: Card lift dan shadow pada interaction
- **Responsive Grid**: Layout mobile-first
- **Empty State**: Pesan user-friendly saat tidak ada hasil

---

## 🐛 Troubleshooting

### Error: "Database connection failed"
- Pastikan MySQL sudah running
- Cek username & password di `application.properties`
- Cek database sudah dibuat

### Error: "Port 8080 already in use"
- Ubah port di `application.properties`:
  ```properties
  server.port=8081
  ```

### Maven command not recognized
- Windows: Gunakan `mvnw.cmd` atau `.\mvnw.cmd`
- Linux/Mac: Gunakan `./mvnw`

---

## 📧 Kontak & Support

Jika ada pertanyaan atau bug, silakan buat issue atau hubungi developer.

---

## 📄 Lisensi

Proyek ini adalah tugas mata kuliah dan dapat dimodifikasi sesuai kebutuhan.

---

**Happy Coding! 🚀**