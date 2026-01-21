package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ceza")
public class Ceza {

    @Id
    @Column(name = "ceza_id")
    private Integer cezaId;

    // CEZA (N) —— (1) UYE
    @ManyToOne
    @JoinColumn(name = "kullanici_id", nullable = false)
    private Uye uye;

    @Column(name = "ceza_turu")
    private String cezaTuru;

    @Column(name = "gun_sayisi")
    private Integer gunSayisi;

    @Column(name = "ceza_miktar")
    private Double cezaMiktar;

    // --- getter / setter ---

    public Integer getCezaId() {
        return cezaId;
    }

    public void setCezaId(Integer cezaId) {
        this.cezaId = cezaId;
    }

    public Uye getUye() {
        return uye;
    }

    public void setUye(Uye uye) {
        this.uye = uye;
    }

    public String getCezaTuru() {
        return cezaTuru;
    }

    public void setCezaTuru(String cezaTuru) {
        this.cezaTuru = cezaTuru;
    }

    public Integer getGunSayisi() {
        return gunSayisi;
    }

    public void setGunSayisi(Integer gunSayisi) {
        this.gunSayisi = gunSayisi;
    }

    public Double getCezaMiktar() {
        return cezaMiktar;
    }

    public void setCezaMiktar(Double cezaMiktar) {
        this.cezaMiktar = cezaMiktar;
    }
}
