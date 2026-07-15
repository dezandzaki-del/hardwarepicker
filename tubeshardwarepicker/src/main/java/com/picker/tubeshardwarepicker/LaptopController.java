package com.picker.tubeshardwarepicker;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LaptopController {

    @Autowired
    private LaptopRepository laptopRepository;

    // =====================================================================
    //  ROUTING UMUM
    // =====================================================================

    // Redirect root ke login
    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }

    // Halaman utama pencarian (untuk User)
    @GetMapping("/home")
    public String home() {
        return "index";
    }

    // =====================================================================
    //  LOGIN & LOGOUT (Multi-role hardcoded)
    // =====================================================================

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String prosesLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {

        if ("admin".equals(username) && "admin123".equals(password)) {
            // Admin → dashboard manajemen
            return "redirect:/admin/dashboard";
        } else if ("user".equals(username) && "user123".equals(password)) {
            // User biasa → halaman pencarian
            return "redirect:/home";
        } else {
            model.addAttribute("error", true);
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login";
    }

    // =====================================================================
    //  PENCARIAN REKOMENDASI (User)
    // =====================================================================

    @GetMapping("/rekomendasi")
    public String getRekomendasi(
            @RequestParam(value = "kategori", defaultValue = "Kuliah / Kerja Standar") String kategori,
            @RequestParam(value = "budget", defaultValue = "0") long budget,
            Model model) {

        List<Laptop> allLaptops = laptopRepository.findAll();

        List<Laptop> laptopRekomendasi = new ArrayList<>();
        for (Laptop laptop : allLaptops) {
            if (laptop.getKategori().equals(kategori) && laptop.getHarga() <= budget) {
                laptopRekomendasi.add(laptop);
            }
        }

        bubbleSort(laptopRekomendasi);

        model.addAttribute("kategori", kategori);
        model.addAttribute("budget", formatRupiah(budget));
        model.addAttribute("laptops", laptopRekomendasi);
        model.addAttribute("totalLaptop", laptopRekomendasi.size());

        return "hasil";
    }

    // =====================================================================
    //  ADMIN — Dashboard (READ)
    // =====================================================================

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        List<Laptop> semualaptop = laptopRepository.findAll();
        model.addAttribute("laptops", semualaptop);
        model.addAttribute("totalLaptop", semualaptop.size());

        // Hitung rata-rata rating
        double avgRating = semualaptop.stream()
                .filter(l -> l.getRating() != null)
                .mapToDouble(Laptop::getRating)
                .average()
                .orElse(0.0);
        model.addAttribute("avgRating", String.format("%.1f", avgRating));

        return "admin-dashboard";
    }

    // =====================================================================
    //  ADMIN — CREATE
    // =====================================================================

    @GetMapping("/admin/laptop/tambah")
    public String formTambah(Model model) {
        model.addAttribute("laptop", new Laptop());
        model.addAttribute("actionUrl", "/admin/laptop/tambah");
        model.addAttribute("pageTitle", "Tambah Laptop Baru");
        return "admin-form";
    }

    @PostMapping("/admin/laptop/tambah")
    public String simpanLaptop(
            @ModelAttribute Laptop laptop,
            RedirectAttributes redirectAttributes) {

        laptopRepository.save(laptop);
        redirectAttributes.addFlashAttribute("sukses", "Laptop \"" + laptop.getNama() + "\" berhasil ditambahkan!");
        return "redirect:/admin/dashboard";
    }

    // =====================================================================
    //  ADMIN — UPDATE
    // =====================================================================

    @GetMapping("/admin/laptop/edit/{id}")
    public String formEdit(@PathVariable Long id, Model model) {
        Optional<Laptop> laptopOpt = laptopRepository.findById(id);
        if (laptopOpt.isEmpty()) {
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("laptop", laptopOpt.get());
        model.addAttribute("actionUrl", "/admin/laptop/edit/" + id);
        model.addAttribute("pageTitle", "Edit Laptop");
        return "admin-form";
    }

    @PostMapping("/admin/laptop/edit/{id}")
    public String updateLaptop(
            @PathVariable Long id,
            @ModelAttribute Laptop laptopBaru,
            RedirectAttributes redirectAttributes) {

        Optional<Laptop> laptopOpt = laptopRepository.findById(id);
        if (laptopOpt.isPresent()) {
            Laptop laptop = laptopOpt.get();
            laptop.setNama(laptopBaru.getNama());
            laptop.setKategori(laptopBaru.getKategori());
            laptop.setHarga(laptopBaru.getHarga());
            laptop.setSpesifikasi(laptopBaru.getSpesifikasi());
            laptop.setKelebihan(laptopBaru.getKelebihan());
            laptop.setKekurangan(laptopBaru.getKekurangan());
            laptop.setGambar(laptopBaru.getGambar());
            laptop.setRating(laptopBaru.getRating());
            laptopRepository.save(laptop);
            redirectAttributes.addFlashAttribute("sukses", "Laptop \"" + laptop.getNama() + "\" berhasil diperbarui!");
        }
        return "redirect:/admin/dashboard";
    }

    // =====================================================================
    //  ADMIN — DELETE
    // =====================================================================

    @PostMapping("/admin/laptop/hapus/{id}")
    public String hapusLaptop(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        Optional<Laptop> laptopOpt = laptopRepository.findById(id);
        if (laptopOpt.isPresent()) {
            String nama = laptopOpt.get().getNama();
            laptopRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("sukses", "Laptop \"" + nama + "\" berhasil dihapus.");
        }
        return "redirect:/admin/dashboard";
    }

    // =====================================================================
    //  UTILITIES
    // =====================================================================

    private void bubbleSort(List<Laptop> laptops) {
        int n = laptops.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (laptops.get(j).getHarga() > laptops.get(j + 1).getHarga()) {
                    Laptop temp = laptops.get(j);
                    laptops.set(j, laptops.get(j + 1));
                    laptops.set(j + 1, temp);
                }
            }
        }
    }

    private String formatRupiah(long number) {
        return String.format("Rp %,d", number).replace(",", ".");
    }
}