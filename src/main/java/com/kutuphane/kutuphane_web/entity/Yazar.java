package com.kutuphane.kutuphane_web.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "yazar")
public class Yazar {

    @Id
    @Column(name = "yazar_id")
    private Integer yazarId;

    @Column(name = "ad", nullable = false)
    private String ad;

    @Column(name = "soyad", nullable = false)
    private String soyad;

    @Column(name = "ulke")
    private String ulke;

    // JSON şişmesin diye ters tarafı gizliyoruz
    @JsonIgnore
    @ManyToMany(mappedBy = "yazarlar")
    private Set<Kitap> kitaplar = new HashSet<>();

    // getter-setter
    public Integer getYazarId() { return yazarId; }
    public void setYazarId(Integer yazarId) { this.yazarId = yazarId; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getSoyad() { return soyad; }
    public void setSoyad(String soyad) { this.soyad = soyad; }

    public String getUlke() { return ulke; }
    public void setUlke(String ulke) { this.ulke = ulke; }

    public Set<Kitap> getKitaplar() { return kitaplar; }
    public void setKitaplar(Set<Kitap> kitaplar) { this.kitaplar = kitaplar; }
}
