package com.picker.tubeshardwarepicker;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "laptop")
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nama laptop tidak boleh kosong")
    @Column(nullable = false)
    private String nama;

    @NotBlank(message = "Kategori tidak boleh kosong")
    @Column(nullable = false)
    private String kategori; // Kuliah / Kerja Standar, Gaming

    @Positive(message = "Harga harus lebih dari 0")
    @Column(nullable = false)
    private Long harga;

    @Column(length = 500)
    private String spesifikasi; // CPU, RAM, Storage, GPU, etc

    @Column(length = 500)
    private String kelebihan;

    @Column(length = 500)
    private String kekurangan;

    @Column(length = 300)
    private String gambar; // URL gambar laptop

    @Column(columnDefinition = "DOUBLE DEFAULT 0")
    private Double rating;

    // Constructors
    public Laptop() {
    }

    public Laptop(String nama, String kategori, Long harga, String spesifikasi) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.spesifikasi = spesifikasi;
        this.rating = 0.0;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public Long getHarga() {
        return harga;
    }

    public void setHarga(Long harga) {
        this.harga = harga;
    }

    public String getSpesifikasi() {
        return spesifikasi;
    }

    public void setSpesifikasi(String spesifikasi) {
        this.spesifikasi = spesifikasi;
    }

    public String getKelebihan() {
        return kelebihan;
    }

    public void setKelebihan(String kelebihan) {
        this.kelebihan = kelebihan;
    }

    public String getKekurangan() {
        return kekurangan;
    }

    public void setKekurangan(String kekurangan) {
        this.kekurangan = kekurangan;
    }

    public String getGambar() {
        return gambar;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "id=" + id +
                ", nama='" + nama + '\'' +
                ", kategori='" + kategori + '\'' +
                ", harga=" + harga +
                ", rating=" + rating +
                '}';
    }
}
