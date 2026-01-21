package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Kategori;
import com.kutuphane.kutuphane_web.repository.KategoriRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kategoriler")
@CrossOrigin
public class KategoriApi {

    private final KategoriRepository repo;

    public KategoriApi(KategoriRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Kategori> liste() {
        return repo.findAll();
    }

    @PostMapping
    public Kategori ekle(@RequestBody Kategori kategori) {
        return repo.save(kategori);
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}
