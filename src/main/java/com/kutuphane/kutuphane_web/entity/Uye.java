package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "uye")
public class Uye {

    @Id
    @Column(name = "kullanici_id")
    private Integer kullaniciId;

    @Column(name = "adres")
    private String adres;

    @Column(name = "telefon")
    private String telefon;

    @Column(name = "sifre", nullable = false)
    private String sifre;

    @Column(name = "isim")
    private String isim;

    @Column(name = "soyisim")
    private String soyisim;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    // UYE (1) —— (N) ODUNC_ALMA
    @OneToMany(mappedBy = "uye")
    private List<OduncAlma> oduncAlmalar;

    // UYE (1) —— (N) CEZA
    @OneToMany(mappedBy = "uye")
    private List<Ceza> cezalar;

    // UYE (1) —— (N) BILDIRIM
    @OneToMany(mappedBy = "uye")
    private List<Bildirim> bildirimler;

    // --- getter / setter ---

    public Integer getKullaniciId() {
        return kullaniciId;
    }

    public void setKullaniciId(Integer kullaniciId) {
        this.kullaniciId = kullaniciId;
    }

    public String getAdres() {
        return adres;
    }

    public void setAdres(String adres) {
        this.adres = adres;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public String getSoyisim() {
        return soyisim;
    }

    public void setSoyisim(String soyisim) {
        this.soyisim = soyisim;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
