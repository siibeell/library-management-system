package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Yayinevi;
import com.kutuphane.kutuphane_web.repository.YayineviRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/yayinevleri")
public class YayineviApi {

    private final YayineviRepository yayineviRepository;

    public YayineviApi(YayineviRepository yayineviRepository) {
        this.yayineviRepository = yayineviRepository;
    }

    @GetMapping
    public List<Yayinevi> listele() {
        return yayineviRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> ekle(@RequestBody Map<String, Object> req) {
        Integer yayineviId = toInt(req.get("yayineviId"));
        String ad = (String) req.get("ad");
        String email = (String) req.get("email");
        String telefon = (String) req.get("telefon");
        String adres = (String) req.get("adres");

        if (yayineviId == null || ad == null || ad.isBlank())
            return ResponseEntity.badRequest().body("yayineviId ve ad zorunlu");

        Yayinevi y = new Yayinevi();
        y.setYayineviId(yayineviId);
        y.setAd(ad);
        y.setEmail(email);
        y.setTelefon(telefon);
        y.setAdres(adres);

        return ResponseEntity.ok(yayineviRepository.save(y));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> sil(@PathVariable Integer id) {
        if (!yayineviRepository.existsById(id)) return ResponseEntity.badRequest().body("Yayınevi bulunamadı");
        yayineviRepository.deleteById(id);
        return ResponseEntity.ok("Silindi");
    }

    private Integer toInt(Object o) {
        if (o == null) return null;
        if (o instanceof Number n) return n.intValue();
        try { return Integer.parseInt(o.toString()); } catch (Exception e) { return null; }
    }
}
