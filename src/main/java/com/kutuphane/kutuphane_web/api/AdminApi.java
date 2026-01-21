package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Admin;
import com.kutuphane.kutuphane_web.repository.AdminRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adminler")
@CrossOrigin
public class AdminApi {

    private final AdminRepository repo;

    public AdminApi(AdminRepository repo) {
        this.repo = repo;
    }

    // Tüm adminleri listele
    @GetMapping
    public List<Admin> liste() {
        return repo.findAll();
    }

    // Admin ekle / güncelle
    @PostMapping
    public Admin ekle(@RequestBody Admin admin) {
        return repo.save(admin);
    }

    // Admin sil
    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        repo.deleteById(id);
    }

    // Basit login (ER diyagramına uygun)
    @PostMapping("/login")
    public boolean login(@RequestBody LoginReq req) {
        return repo.findByEmail(req.email.trim().toLowerCase())
            .map(a -> a.getSifre().equals(req.sifre))
            .orElse(false);
        }

    // --- DTO ---
    public static class LoginReq {
        public String email;
        public String sifre;
    }
}
