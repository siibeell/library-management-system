package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Yazar;
import com.kutuphane.kutuphane_web.repository.YazarRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/yazarlar")
@CrossOrigin
public class YazarApi {

    private final YazarRepository repo;

    public YazarApi(YazarRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Yazar> liste() {
        return repo.findAll();
    }

    @PostMapping
    public Yazar ekle(@RequestBody Yazar yazar) {
        return repo.save(yazar);
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}
