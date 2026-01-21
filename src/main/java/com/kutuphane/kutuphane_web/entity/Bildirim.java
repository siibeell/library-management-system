package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bildirim")
public class Bildirim {

    @Id
    @Column(name = "bildirim_id")
    private Integer bildirimId;

    // BILDIRIM (N) —— (1) UYE
    @ManyToOne
    @JoinColumn(name = "kullanici_id", nullable = false)
    private Uye uye;

    @Column(name = "tarih")
    private LocalDate tarih;

    @Column(name = "mesaj", nullable = false)
    private String mesaj;

    // --- getter / setter ---

    public Integer getBildirimId() {
        return bildirimId;
    }

    public void setBildirimId(Integer bildirimId) {
        this.bildirimId = bildirimId;
    }

    public Uye getUye() {
        return uye;
    }

    public void setUye(Uye uye) {
        this.uye = uye;
    }

    public LocalDate getTarih() {
        return tarih;
    }

    public void setTarih(LocalDate tarih) {
        this.tarih = tarih;
    }

    public String getMesaj() {
        return mesaj;
    }

    public void setMesaj(String mesaj) {
        this.mesaj = mesaj;
    }
}
