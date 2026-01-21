package com.kutuphane.kutuphane_web.repository;

import com.kutuphane.kutuphane_web.entity.OduncAlma;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OduncAlmaRepository extends JpaRepository<OduncAlma, Integer> {

    // Henüz iade edilmemiş ödünçler
    List<OduncAlma> findByIadeTarihiIsNull();

    // Bir üyenin ödünçleri
    List<OduncAlma> findByUye_KullaniciId(Integer kullaniciId);

    // Bir kitabın ödünçleri
    List<OduncAlma> findByKitap_KitapId(Integer kitapId);
}
