package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Ceza;
import com.kutuphane.kutuphane_web.repository.CezaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cezalar")
@CrossOrigin
public class CezaApi {

    private final CezaRepository repo;

    public CezaApi(CezaRepository repo) {
        this.repo = repo;
    }

    // Tüm cezaları listele
    @GetMapping
    public List<Ceza> liste() {
        return repo.findAll();
    }

    // Ceza ekle / güncelle
    @PostMapping
    public Ceza ekle(@RequestBody Ceza ceza) {
        return repo.save(ceza);
    }

    // Ceza sil
    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}
