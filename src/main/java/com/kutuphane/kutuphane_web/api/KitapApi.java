package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Kitap;
import com.kutuphane.kutuphane_web.entity.Konum;
import com.kutuphane.kutuphane_web.entity.Yayinevi;
import com.kutuphane.kutuphane_web.repository.KitapRepository;
import com.kutuphane.kutuphane_web.repository.KonumRepository;
import com.kutuphane.kutuphane_web.repository.YayineviRepository;
import com.kutuphane.kutuphane_web.entity.Yazar;
import com.kutuphane.kutuphane_web.repository.YazarRepository;
import com.kutuphane.kutuphane_web.entity.Kategori;
import com.kutuphane.kutuphane_web.repository.KategoriRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/kitaplar")
public class KitapApi {

    private final KitapRepository kitapRepository;
    private final KonumRepository konumRepository;
    private final YayineviRepository yayineviRepository;
    private final YazarRepository yazarRepository;
    private final KategoriRepository kategoriRepository;


   public KitapApi(
        KitapRepository kitapRepository,
        KonumRepository konumRepository,
        YayineviRepository yayineviRepository,
        YazarRepository yazarRepository,
        KategoriRepository kategoriRepository

) {
    this.kitapRepository = kitapRepository;
    this.konumRepository = konumRepository;
    this.yayineviRepository = yayineviRepository;
    this.yazarRepository = yazarRepository;
    this.kategoriRepository = kategoriRepository;
}


    @GetMapping
    public List<Kitap> listele() {
        return kitapRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> ekle(@RequestBody Map<String, Object> req) {

        Integer kitapId = toInt(req.get("kitapId"));
        String baslik = (String) req.get("baslik");
        Integer yayinYili = toInt(req.get("yayinYili"));
        String durum = (String) req.get("durum");
        Integer konumId = toInt(req.get("konumId"));
        Integer yayineviId = toInt(req.get("yayineviId"));

        if (kitapId == null || baslik == null || baslik.isBlank() ||
            yayinYili == null || konumId == null || yayineviId == null) {
            return ResponseEntity.badRequest().body("Eksik alan var");
        }

        Konum konum = konumRepository.findById(konumId).orElse(null);
        if (konum == null) return ResponseEntity.badRequest().body("Konum bulunamadı");

        Yayinevi yayinevi = yayineviRepository.findById(yayineviId).orElse(null);
        if (yayinevi == null) return ResponseEntity.badRequest().body("Yayınevi bulunamadı");

        Kitap kitap = new Kitap();
        kitap.setKitapId(kitapId);
        kitap.setBaslik(baslik);
        kitap.setYayinYili(yayinYili);
        kitap.setDurum(durum != null ? durum : "Mevcut");
        kitap.setKonum(konum);
        kitap.setYayinevi(yayinevi);

        return ResponseEntity.ok(kitapRepository.save(kitap));
    }
    @DeleteMapping("/{id}")
public ResponseEntity<?> sil(@PathVariable Integer id) {
    if (!kitapRepository.existsById(id)) {
        return ResponseEntity.badRequest().body("Kitap bulunamadı");
    }
    kitapRepository.deleteById(id);
    return ResponseEntity.ok("Silindi");
}
@PutMapping("/{kitapId}/kategori/{kategoriId}")
public ResponseEntity<?> kitabaKategoriEkle(
        @PathVariable Integer kitapId,
        @PathVariable Integer kategoriId
) {
    Kitap kitap = kitapRepository.findById(kitapId).orElse(null);
    if (kitap == null)
        return ResponseEntity.badRequest().body("Kitap bulunamadı");

    Kategori kategori = kategoriRepository.findById(kategoriId).orElse(null);
    if (kategori == null)
        return ResponseEntity.badRequest().body("Kategori bulunamadı");

    kitap.getKategoriler().add(kategori);
    return ResponseEntity.ok(kitapRepository.save(kitap));
}

@PutMapping("/{kitapId}/yazar/{yazarId}")
public ResponseEntity<?> kitabaYazarEkle(
        @PathVariable Integer kitapId,
        @PathVariable Integer yazarId
) {
    Kitap kitap = kitapRepository.findById(kitapId).orElse(null);
    if (kitap == null) return ResponseEntity.badRequest().body("Kitap bulunamadı");

    Yazar yazar = yazarRepository.findById(yazarId).orElse(null);
    if (yazar == null) return ResponseEntity.badRequest().body("Yazar bulunamadı");

    kitap.getYazarlar().add(yazar);
    return ResponseEntity.ok(kitapRepository.save(kitap));
}

    private Integer toInt(Object o) {
        if (o == null) return null;
        if (o instanceof Number n) return n.intValue();
        try { return Integer.parseInt(o.toString()); }
        catch (Exception e) { return null; }
    }
}
