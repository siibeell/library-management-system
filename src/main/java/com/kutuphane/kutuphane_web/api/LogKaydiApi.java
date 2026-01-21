package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.LogKaydi;
import com.kutuphane.kutuphane_web.repository.LogKaydiRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/log-kayitlari")
@CrossOrigin
public class LogKaydiApi {

    private final LogKaydiRepository repo;

    public LogKaydiApi(LogKaydiRepository repo) {
        this.repo = repo;
    }

    // Tüm log kayıtlarını listele
    @GetMapping
    public List<LogKaydi> liste() {
        return repo.findAll();
    }

    // Log kaydı ekle
    @PostMapping
    public LogKaydi ekle(@RequestBody LogKaydi log) {
        return repo.save(log);
    }

    // Log kaydı sil
    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}
