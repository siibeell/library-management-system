package com.kutuphane.kutuphane_web.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class OduncService {

    private final JdbcTemplate jdbcTemplate;

    public OduncService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * TRANSACTION TEST METODU
     * - ödünç ekler
     * - kitap durumunu günceller
     * - bilerek hata fırlatır
     * => her şey geri alınmalı
     */
    @Transactional
    public void oduncVerRollbackTest(int kullaniciId, int kitapId) {

        // 1) Ödünç kaydı ekle
        jdbcTemplate.update(
                "INSERT INTO odunc_alma (odunc_id, kullanici_id, kitap_id, odunc_alma_tarihi, teslim_tarihi) " +
                "VALUES (nextval('seq_odunc_id'), ?, ?, ?, ?)",
                kullaniciId,
                kitapId,
                LocalDate.now(),
                LocalDate.now().plusDays(14)
        );

        // 2) Kitap durumunu değiştir
        jdbcTemplate.update(
                "UPDATE kitap SET durum='Ödünçte' WHERE kitap_id=?",
                kitapId
        );

        // 3) BİLEREK HATA → rollback tetiklensin
        if (true) {
            throw new RuntimeException("TEST AMAÇLI HATA – ROLLBACK OLMALI");
        }
    }
}
