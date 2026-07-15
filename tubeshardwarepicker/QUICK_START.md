# 🚀 Quick Start Guide

## ⚡ Startup Cepat dalam 3 Langkah

### 1️⃣ Bersihkan & Build Project
```bash
cd d:\kuliyeah\tubes\TubesHardwarePicker\tubeshardwarepicker
mvnw clean install
```

Tunggu hingga selesai (mungkin 2-5 menit untuk download dependencies)

### 2️⃣ Jalankan Aplikasi
```bash
mvnw spring-boot:run
```

Atau jika ingin lebih cepat (skip tests):
```bash
mvnw spring-boot:run -DskipTests
```

Tunggu hingga melihat pesan:
```
Started TubeshardwarepickerApplication in X.XXX seconds
```

### 3️⃣ Akses Aplikasi
Buka browser dan pergi ke:
```
http://localhost:8080
```

---

## ✨ Apa yang Sudah Siap

### ✅ Controller
- Home page (`/`)
- Search endpoint (`/rekomendasi`)
- Bubble Sort algorithm

### ✅ Database
- Laptop entity dengan 10 fields
- Repository dengan custom queries
- 10 sampel laptop auto-inserted

### ✅ UI
- Modern glass-morphism design
- Responsive (mobile, tablet, desktop)
- Smooth animations
- Intuitive user interface

### ✅ Documentation
- Complete README.md
- This Quick Start Guide
- Completion Report

---

## 🎮 Testing the App

1. **Home Page**
   - ✅ Form kategori & budget
   - ✅ Beautiful gradient background
   - ✅ Smooth animations

2. **Search Results**
   - ✅ Filter by kategori
   - ✅ Filter by budget
   - ✅ Sorted dari termurah
   - ✅ Show laptop details

3. **Responsive Design**
   - ✅ Test di mobile: Press F12 (Developer Tools)
   - ✅ Toggle Device Toolbar (Ctrl+Shift+M)

---

## ❌ Troubleshooting

### Error: "Connection to localhost:3306 refused"
**Solution:** 
- Start MySQL service
- Check database credentials di `application.properties`

### Error: "Port 8080 already in use"
**Solution:**
- Change port di `application.properties`:
```properties
server.port=8081
```

### Blank page atau tidak ada data
**Solution:**
- Tunggu hingga startup complete (lihat console)
- Refresh browser (Ctrl+F5)

### Maven command not recognized
**Solution:**
- Pastikan di folder `tubeshardwarepicker`
- Gunakan `mvnw` (Windows) atau `./mvnw` (Linux/Mac)

---

## 📁 Project Structure

```
tubeshardwarepicker/
├── src/main/java/.../
│   ├── LaptopController.java     ← Main controller
│   ├── Laptop.java               ← Entity class
│   ├── LaptopRepository.java     ← Data layer
│   └── DataInitializer.java      ← Sample data
├── src/main/resources/
│   ├── application.properties    ← Config
│   ├── templates/
│   │   ├── index.html           ← Home
│   │   └── hasil.html           ← Results
│   └── static/css/
│       └── styles.css           ← Styling
├── pom.xml                       ← Dependencies
└── README.md                     ← Full docs
```

---

## 🎯 File Terbaru yang Dibuat

1. **LaptopController.java** - RESTful controller
2. **Laptop.java** - JPA entity
3. **LaptopRepository.java** - Data access
4. **DataInitializer.java** - Sample data loader
5. **index.html** - Home page (improved)
6. **hasil.html** - Results page (improved)
7. **styles.css** - Global stylesheet
8. **README.md** - Full documentation
9. **COMPLETION_REPORT.md** - Detail summary

---

## 💻 Commands Reference

```bash
# Build project
mvnw clean install

# Run project
mvnw spring-boot:run

# Run tanpa test
mvnw spring-boot:run -DskipTests

# Build WAR file
mvnw clean package

# Clean project
mvnw clean
```

---

## 🌐 API Endpoints

```
GET http://localhost:8080/
  → Home page dengan form

GET http://localhost:8080/rekomendasi?kategori=Kuliah&budget=8000000
  → Search results dengan filtering & sorting
```

---

## 📊 Sample Data

Aplikasi includes 10 laptop sampel:

**Kategori: Kuliah / Kerja Standar**
- ASUS VivoBook 15 - Rp 6.5 Juta
- HP Pavilion 14 - Rp 7.2 Juta
- Lenovo IdeaPad 3 - Rp 5.8 Juta
- Dell Inspiron 15 - Rp 7.5 Juta
- ASUS VivoBook 14 - Rp 5.5 Juta
- Lenovo ThinkBook 14 - Rp 8.2 Juta

**Kategori: Gaming**
- ASUS TUF Gaming F15 - Rp 15 Juta
- ASUS ROG Zephyrus G14 - Rp 22 Juta
- MSI GE76 Raider - Rp 18.5 Juta
- Acer Predator Helios 300 - Rp 16.5 Juta

---

## 🎉 You're All Set!

Aplikasi Anda sudah lengkap dan siap digunakan.

**Happy Coding!** 🚀
