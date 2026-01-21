package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.KutuphaneGorevlisi;
import com.kutuphane.kutuphane_web.repository.KutuphaneGorevlisiRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kutuphane-gorevlileri")
@CrossOrigin
public class KutuphaneGorevlisiApi {

    private final KutuphaneGorevlisiRepository repo;

    public KutuphaneGorevlisiApi(KutuphaneGorevlisiRepository repo) {
        this.repo = repo;
    }

    // Tüm görevlileri listele
    @GetMapping
    public List<KutuphaneGorevlisi> liste() {
        return repo.findAll();
    }

    // Görevli ekle / güncelle
    @PostMapping
    public KutuphaneGorevlisi ekle(@RequestBody KutuphaneGorevlisi gorevli) {
        return repo.save(gorevli);
    }

    // Görevli sil
    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        repo.deleteById(id);
    }

    // Basit login (ER diyagramına uygun)
    @PostMapping("/login")
    public boolean login(@RequestBody LoginReq req) {
        return repo.findByEmail(req.email)
                .map(a -> a.getSifre().equals(req.sifre))
                .orElse(false);
    }

    // --- DTO ---
    public static class LoginReq {
        public String email;
        public String sifre;
    }
}
