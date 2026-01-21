package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "odunc_alma")
public class OduncAlma {

    @Id
    @Column(name = "odunc_id")
    private Integer oduncId;

    @ManyToOne
    @JoinColumn(name = "kullanici_id")
    private Uye uye;

    @ManyToOne
    @JoinColumn(name = "kitap_id")
    private Kitap kitap;

    @Column(name = "odunc_alma_tarihi")
    private LocalDate oduncAlmaTarihi;

    @Column(name = "teslim_tarihi")
    private LocalDate teslimTarihi;

    @Column(name = "iade_tarihi")
    private LocalDate iadeTarihi;

    public Integer getOduncId() {
        return oduncId;
    }

    public void setOduncId(Integer oduncId) {
        this.oduncId = oduncId;
    }

    public Uye getUye() {
        return uye;
    }

    public void setUye(Uye uye) {
        this.uye = uye;
    }

    public Kitap getKitap() {
        return kitap;
    }

    public void setKitap(Kitap kitap) {
        this.kitap = kitap;
    }

    public LocalDate getOduncAlmaTarihi() {
        return oduncAlmaTarihi;
    }

    public void setOduncAlmaTarihi(LocalDate oduncAlmaTarihi) {
        this.oduncAlmaTarihi = oduncAlmaTarihi;
    }

    public LocalDate getTeslimTarihi() {
        return teslimTarihi;
    }

    public void setTeslimTarihi(LocalDate teslimTarihi) {
        this.teslimTarihi = teslimTarihi;
    }

    public LocalDate getIadeTarihi() {
        return iadeTarihi;
    }

    public void setIadeTarihi(LocalDate iadeTarihi) {
        this.iadeTarihi = iadeTarihi;
    }
}
