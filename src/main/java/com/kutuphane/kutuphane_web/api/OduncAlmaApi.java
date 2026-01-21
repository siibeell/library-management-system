package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Kitap;
import com.kutuphane.kutuphane_web.entity.OduncAlma;
import com.kutuphane.kutuphane_web.entity.Uye;
import com.kutuphane.kutuphane_web.repository.KitapRepository;
import com.kutuphane.kutuphane_web.repository.OduncAlmaRepository;
import com.kutuphane.kutuphane_web.repository.UyeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/oduncler")
@CrossOrigin
public class OduncAlmaApi {

    private final OduncAlmaRepository oduncRepo;
    private final UyeRepository uyeRepo;
    private final KitapRepository kitapRepo;

    public OduncAlmaApi(OduncAlmaRepository oduncRepo,
                        UyeRepository uyeRepo,
                        KitapRepository kitapRepo) {
        this.oduncRepo = oduncRepo;
        this.uyeRepo = uyeRepo;
        this.kitapRepo = kitapRepo;
    }

    // Tüm ödünçler
    @GetMapping
    public List<OduncAlma> listele() {
        return oduncRepo.findAll();
    }

    // Aktif (iade edilmemiş) ödünçler
    @GetMapping("/aktif")
    public List<OduncAlma> aktifOduncler() {
        return oduncRepo.findByIadeTarihiIsNull();
    }

    // Yeni ödünç alma
    @PostMapping
    public OduncAlma oduncAl(@RequestParam Integer oduncId,
                             @RequestParam Integer kullaniciId,
                             @RequestParam Integer kitapId,
                             @RequestParam String teslimTarihi) {

        Uye uye = uyeRepo.findById(kullaniciId).orElseThrow();
        Kitap kitap = kitapRepo.findById(kitapId).orElseThrow();

        OduncAlma o = new OduncAlma();
        o.setOduncId(oduncId);
        o.setUye(uye);
        o.setKitap(kitap);
        o.setOduncAlmaTarihi(LocalDate.now());
        o.setTeslimTarihi(LocalDate.parse(teslimTarihi));
        o.setIadeTarihi(null);

        return oduncRepo.save(o);
    }

    // İade et
    @PostMapping("/iade/{oduncId}")
    public OduncAlma iadeEt(@PathVariable Integer oduncId) {
        OduncAlma o = oduncRepo.findById(oduncId).orElseThrow();
        o.setIadeTarihi(LocalDate.now());
        return oduncRepo.save(o);
    }
}
