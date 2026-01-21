package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "kitap_islem")
public class KitapIslem {

    @Id
    @Column(name = "islem_id")
    private Integer islemId;

    // KITAP_ISLEM (N) —— (1) KITAP
    @ManyToOne
    @JoinColumn(name = "kitap_id", nullable = false)
    private Kitap kitap;

    // KITAP_ISLEM (N) —— (1) KUTUPHANE_GOREVLISI
    @ManyToOne
    @JoinColumn(name = "gorevli_id", nullable = false)
    private KutuphaneGorevlisi gorevli;

    @Column(name = "islem_turu", nullable = false)
    private String islemTuru;

    @Column(name = "tarih")
    private LocalDate tarih;

    // --- getter / setter ---

    public Integer getIslemId() {
        return islemId;
    }

    public void setIslemId(Integer islemId) {
        this.islemId = islemId;
    }

    public Kitap getKitap() {
        return kitap;
    }

    public void setKitap(Kitap kitap) {
        this.kitap = kitap;
    }

    public KutuphaneGorevlisi getGorevli() {
        return gorevli;
    }

    public void setGorevli(KutuphaneGorevlisi gorevli) {
        this.gorevli = gorevli;
    }

    public String getIslemTuru() {
        return islemTuru;
    }

    public void setIslemTuru(String islemTuru) {
        this.islemTuru = islemTuru;
    }

    public LocalDate getTarih() {
        return tarih;
    }

    public void setTarih(LocalDate tarih) {
        this.tarih = tarih;
    }
}
