package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Uye;
import com.kutuphane.kutuphane_web.repository.UyeRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/uyeler")
public class UyeApi {

    private final UyeRepository uyeRepository;

    public UyeApi(UyeRepository uyeRepository) {
        this.uyeRepository = uyeRepository;
    }

    @GetMapping
    public List<Uye> listele() {
        return uyeRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> ekle(@RequestBody Map<String, Object> req) {

        Integer kullaniciId = toInt(req.get("kullaniciId"));
        String isim = str(req.get("isim"));
        String soyisim = str(req.get("soyisim"));
        String email = str(req.get("email"));
        String adres = str(req.get("adres"));
        String telefon = str(req.get("telefon"));
        String sifre = str(req.get("sifre"));

        if (kullaniciId == null || isim.isBlank() || soyisim.isBlank()
                || email.isBlank() || sifre.isBlank()) {
            return ResponseEntity.badRequest().body("Eksik alan var");
        }

        if (uyeRepository.existsByEmail(email)) {
            return ResponseEntity.badRequest().body("Bu email zaten kayıtlı");
        }

        Uye u = new Uye();
        u.setKullaniciId(kullaniciId);
        u.setIsim(isim);
        u.setSoyisim(soyisim);
        u.setEmail(email);
        u.setAdres(adres);
        u.setTelefon(telefon);
        u.setSifre(sifre);

        return ResponseEntity.ok(uyeRepository.save(u));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> sil(@PathVariable Integer id) {
        if (!uyeRepository.existsById(id)) {
            return ResponseEntity.badRequest().body("Üye bulunamadı");
        }
        uyeRepository.deleteById(id);
        return ResponseEntity.ok("Silindi");
    }

    // ===== LOGIN =====
    @PostMapping("/login")
    public boolean login(@RequestBody LoginReq req) {
        return uyeRepository.findByEmail(req.email)
                .map(u -> u.getSifre().equals(req.sifre))
                .orElse(false);
    }

    // --- DTO ---
    public static class LoginReq {
        public String email;
        public String sifre;
    }

    // ===== yardımcılar =====
    private Integer toInt(Object o) {
        if (o == null) return null;
        if (o instanceof Number n) return n.intValue();
        try { return Integer.parseInt(o.toString()); }
        catch (Exception e) { return null; }
    }

    private String str(Object o) {
        return o == null ? "" : o.toString().trim();
    }
}
