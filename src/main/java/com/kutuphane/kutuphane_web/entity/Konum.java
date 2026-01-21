package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "konum")
public class Konum {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "konum_id")
    private Integer konumId;

    @Column(name = "raf_kodu", length = 50, nullable = false)
    private String rafKodu;

    @Column(name = "kat_no", nullable = false)
    private Integer katNo;

    @Column(nullable = false)
    private Integer sira;

    public Integer getKonumId() {
        return konumId;
    }

    public void setKonumId(Integer konumId) {
        this.konumId = konumId;
    }

    public String getRafKodu() {
        return rafKodu;
    }

    public void setRafKodu(String rafKodu) {
        this.rafKodu = rafKodu;
    }

    public Integer getKatNo() {
        return katNo;
    }

    public void setKatNo(Integer katNo) {
        this.katNo = katNo;
    }

    public Integer getSira() {
        return sira;
    }

    public void setSira(Integer sira) {
        this.sira = sira;
    }
}

