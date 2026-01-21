package com.kutuphane.kutuphane_web.entity;


import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "kitap")
public class Kitap {
    @Id
    @Column(name = "kitap_id")
    private Integer kitapId;

    @Column(nullable = false, length = 255)
    private String baslik;

    @Column(name = "yayin_yili")
    private Integer yayinYili;

    @Column(length = 50)
    private String durum;

   @ManyToOne(fetch = FetchType.EAGER, optional = false)
@JoinColumn(name = "konum_id")
private Konum konum;

@ManyToOne(fetch = FetchType.EAGER, optional = false)
@JoinColumn(name = "yayinevi_id")
private Yayinevi yayinevi;

@ManyToMany(fetch = FetchType.EAGER)
@JoinTable(
        name = "kitap_yazar",
        joinColumns = @JoinColumn(name = "kitap_id"),
        inverseJoinColumns = @JoinColumn(name = "yazar_id")
)
private Set<Yazar> yazarlar = new HashSet<>();

@ManyToMany(fetch = FetchType.EAGER)
@JoinTable(
        name = "kitap_kategori",
        joinColumns = @JoinColumn(name = "kitap_id"),
        inverseJoinColumns = @JoinColumn(name = "kategori_id")
)
private Set<Kategori> kategoriler = new HashSet<>();



    public Integer getKitapId() { return kitapId; }
    public void setKitapId(Integer kitapId) { this.kitapId = kitapId; }
    public String getBaslik() { return baslik; }
    public void setBaslik(String baslik) { this.baslik = baslik; }
    public Integer getYayinYili() { return yayinYili; }
    public void setYayinYili(Integer yayinYili) { this.yayinYili = yayinYili; }
    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }
    public Konum getKonum() { return konum; }
    public void setKonum(Konum konum) { this.konum = konum; }
    public Yayinevi getYayinevi() { return yayinevi; }
    public void setYayinevi(Yayinevi yayinevi) { this.yayinevi = yayinevi; }
    public Set<Yazar> getYazarlar() { return yazarlar; }
    public void setYazarlar(Set<Yazar> yazarlar) { this.yazarlar = yazarlar; }
    public Set<Kategori> getKategoriler() { return kategoriler; }
    public void setKategoriler(Set<Kategori> kategoriler) { this.kategoriler = kategoriler; }

}
