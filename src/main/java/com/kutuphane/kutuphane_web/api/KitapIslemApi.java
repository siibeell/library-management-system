package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.KitapIslem;
import com.kutuphane.kutuphane_web.repository.KitapIslemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kitap-islemleri")
@CrossOrigin
public class KitapIslemApi {

    private final KitapIslemRepository repo;

    public KitapIslemApi(KitapIslemRepository repo) {
        this.repo = repo;
    }

    // Tüm kitap işlemlerini listele
    @GetMapping
    public List<KitapIslem> liste() {
        return repo.findAll();
    }

    // Kitap işlemi ekle
    @PostMapping
    public KitapIslem ekle(@RequestBody KitapIslem islem) {
        return repo.save(islem);
    }

    // Kitap işlemi sil
    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}
