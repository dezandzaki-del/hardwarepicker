package com.picker.tubeshardwarepicker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private LaptopRepository laptopRepository;

    @Override
    public void run(String... args) throws Exception {
        // Cek apakah database sudah memiliki data
        if (laptopRepository.count() == 0) {
            // Insert data sampel
            insertSampleData();
        }
    }

    private void insertSampleData() {
        // Laptop Kategori Kuliah / Kerja Standar
        Laptop laptop1 = new Laptop(
                "ASUS VivoBook 15",
                "Kuliah / Kerja Standar",
                6500000L,
                "Intel Core i5, RAM 8GB, SSD 512GB, Windows 11"
        );
        laptop1.setKelebihan("Performa cukup, desain tipis, harga terjangkau");
        laptop1.setKekurangan("RAM tidak dapat upgrade, GPU terintegrasi");
        laptop1.setRating(4.2);
        laptop1.setGambar("asus_vivobook_low.jpg");

        Laptop laptop2 = new Laptop(
                "HP Pavilion 14",
                "Kuliah / Kerja Standar",
                7200000L,
                "Intel Core i5, RAM 8GB, SSD 256GB, Windows 11"
        );
        laptop2.setKelebihan("Display bagus, baterai tahan lama");
        laptop2.setKekurangan("Storage kecil, upgrade terbatas");
        laptop2.setRating(4.0);
        laptop2.setGambar("hp_pavilion14.jpg");

        Laptop laptop3 = new Laptop(
                "Lenovo IdeaPad 3",
                "Kuliah / Kerja Standar",
                5800000L,
                "AMD Ryzen 5, RAM 8GB, SSD 512GB, Windows 11"
        );
        laptop3.setKelebihan("Harga murah, prosesor bagus, SSD besar");
        laptop3.setKekurangan("Build quality biasa");
        laptop3.setRating(3.8);
        laptop3.setGambar("lenovo_slim3.jpg");

        Laptop laptop4 = new Laptop(
                "Dell Inspiron 15",
                "Kuliah / Kerja Standar",
                7500000L,
                "Intel Core i7, RAM 8GB, SSD 512GB, Windows 11"
        );
        laptop4.setKelebihan("Performa tinggi, desain elegan, keyboard nyaman");
        laptop4.setKekurangan("Harga sedikit mahal");
        laptop4.setRating(4.3);
        laptop4.setGambar("dell_inspiron15.webp");

        // Laptop Kategori Gaming
        Laptop laptop5 = new Laptop(
                "ASUS TUF Gaming F15",
                "Gaming",
                15000000L,
                "Intel Core i7, RTX 3050 Ti, RAM 16GB, SSD 512GB"
        );
        laptop5.setKelebihan("Gaming performance solid, suhu terjaga, harga kompetitif");
        laptop5.setKekurangan("Bobot agak berat, design kurang premium");
        laptop5.setRating(4.5);
        laptop5.setGambar("https://laptopmedia.com/wp-content/uploads/2021/05/2-88.jpg");

        Laptop laptop6 = new Laptop(
                "ASUS ROG Zephyrus G14",
                "Gaming",
                22000000L,
                "AMD Ryzen 9, RTX 3060, RAM 16GB, SSD 1TB"
        );
        laptop6.setKelebihan("Performa tinggi, desain premium, portable");
        laptop6.setKekurangan("Harga mahal, battery drain cepat saat gaming");
        laptop6.setRating(4.7);
        laptop6.setGambar("https://www.lydogbillede.dk/wp-content/uploads/2020/10/Asus-ROG-Zephyrus-G14.jpg");

        Laptop laptop7 = new Laptop(
                "MSI GE76 Raider",
                "Gaming",
                18500000L,
                "Intel Core i7, RTX 3060, RAM 16GB, SSD 512GB"
        );
        laptop7.setKelebihan("Gaming performa sangat baik, pendingin efektif");
        laptop7.setKekurangan("Bobot berat, layar bisa lebih baik");
        laptop7.setRating(4.4);
        laptop7.setGambar("https://m.media-amazon.com/images/I/71Ki7Jjys9L._AC_SL1500_.jpg");

        Laptop laptop8 = new Laptop(
                "Acer Predator Helios 300",
                "Gaming",
                16500000L,
                "Intel Core i7, RTX 3050, RAM 16GB, SSD 512GB"
        );
        laptop8.setKelebihan("Value for money, performance baik, build solid");
        laptop8.setKekurangan("Suara kipas bising");
        laptop8.setRating(4.2);
        laptop8.setGambar("https://m.media-amazon.com/images/I/71sS7G5ZpQL._AC_.jpg");

        Laptop laptop9 = new Laptop(
                "ASUS VivoBook 14",
                "Kuliah / Kerja Standar",
                5500000L,
                "Intel Core i3, RAM 8GB, SSD 256GB, Windows 11"
        );
        laptop9.setKelebihan("Harga sangat terjangkau, desain stylish");
        laptop9.setKekurangan("Prosesor entry-level, storage kecil");
        laptop9.setRating(3.7);
        laptop9.setGambar("asus_vivobook14.jpg");

        Laptop laptop10 = new Laptop(
                "Lenovo ThinkBook 14",
                "Kuliah / Kerja Standar",
                8200000L,
                "Intel Core i5, RAM 8GB, SSD 512GB, Windows 11"
        );
        laptop10.setKelebihan("Keyboard excellent, kualitas build baik");
        laptop10.setKekurangan("Harga sedikit premium");
        laptop10.setRating(4.1);
        laptop10.setGambar("thinkbook14.webp");

        // Save to database
        laptopRepository.save(laptop1);
        laptopRepository.save(laptop2);
        laptopRepository.save(laptop3);
        laptopRepository.save(laptop4);
        laptopRepository.save(laptop5);
        laptopRepository.save(laptop6);
        laptopRepository.save(laptop7);
        laptopRepository.save(laptop8);
        laptopRepository.save(laptop9);
        laptopRepository.save(laptop10);

        System.out.println("✅ Sample data initialized successfully!");
    }
}