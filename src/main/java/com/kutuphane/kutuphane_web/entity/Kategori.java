package com.kutuphane.kutuphane_web.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "kategori")
public class Kategori {

    @Id
    @Column(name = "kategori_id")
    private Integer kategoriId;

    @Column(name = "kategori_adi", nullable = false)
    private String kategoriAdi;

    @JsonIgnore
    @ManyToMany(mappedBy = "kategoriler")
    private Set<Kitap> kitaplar = new HashSet<>();

    public Integer getKategoriId() { return kategoriId; }
    public void setKategoriId(Integer kategoriId) { this.kategoriId = kategoriId; }

    public String getKategoriAdi() { return kategoriAdi; }
    public void setKategoriAdi(String kategoriAdi) { this.kategoriAdi = kategoriAdi; }

    public Set<Kitap> getKitaplar() { return kitaplar; }
    public void setKitaplar(Set<Kitap> kitaplar) { this.kitaplar = kitaplar; }
}
