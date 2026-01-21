package com.kutuphane.kutuphane_web.api;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kutuphane.kutuphane_web.entity.Konum;
import com.kutuphane.kutuphane_web.repository.KonumRepository;

@RestController
@RequestMapping("/api/konumlar")
public class KonumApi {

    private final KonumRepository konumRepository;

    public KonumApi(KonumRepository konumRepository) {
        this.konumRepository = konumRepository;
    }

    @GetMapping
    public List<Konum> listele() {
        return konumRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> ekle(@RequestBody Map<String, Object> req) {

        String rafKodu = (String) req.get("rafKodu");
        Integer katNo = toInt(req.get("katNo"));
        Integer sira = toInt(req.get("sira"));

        if (rafKodu == null || katNo == null || sira == null) {
            return ResponseEntity.badRequest().body("rafKodu, katNo ve sira zorunlu");
        }

        Konum k = new Konum();
        k.setRafKodu(rafKodu);
        k.setKatNo(katNo);
        k.setSira(sira);

        return ResponseEntity.ok(konumRepository.save(k));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> sil(@PathVariable Integer id) {
        if (!konumRepository.existsById(id)) {
            return ResponseEntity.badRequest().body("Konum bulunamadı");
        }
        konumRepository.deleteById(id);
        return ResponseEntity.ok("Silindi");
    }

    private Integer toInt(Object o) {
        if (o == null) return null;
        if (o instanceof Number n) return n.intValue();
        try {
            return Integer.parseInt(o.toString());
        } catch (Exception e) {
            return null;
        }
    }
}
