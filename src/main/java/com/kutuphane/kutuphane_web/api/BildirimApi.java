package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Bildirim;
import com.kutuphane.kutuphane_web.repository.BildirimRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bildirimler")
@CrossOrigin
public class BildirimApi {

    private final BildirimRepository repo;

    public BildirimApi(BildirimRepository repo) {
        this.repo = repo;
    }

    // Tüm bildirimleri listele
    @GetMapping
    public List<Bildirim> liste() {
        return repo.findAll();
    }

    // Bildirim ekle / güncelle
    @PostMapping
    public Bildirim ekle(@RequestBody Bildirim bildirim) {
        return repo.save(bildirim);
    }

    // Bildirim sil
    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}
