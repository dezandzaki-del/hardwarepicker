package com.picker.tubeshardwarepicker;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaptopRepository extends JpaRepository<Laptop, Long> {
    
    // Custom query methods
    List<Laptop> findByKategori(String kategori);
    
    List<Laptop> findByHargaLessThanEqual(Long harga);
    
    List<Laptop> findByKategoriAndHargaLessThanEqual(String kategori, Long harga);
}
