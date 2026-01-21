package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "yayinevi")
public class Yayinevi {
    @Id
    @Column(name = "yayinevi_id")
    private Integer yayineviId;

    @Column(nullable = false, length = 150)
    private String ad;

    @Column(length = 150)
    private String email;

    @Column(length = 20)
    private String telefon;

    @Column(length = 255)
    private String adres;

    public Integer getYayineviId() { return yayineviId; }
    public void setYayineviId(Integer yayineviId) { this.yayineviId = yayineviId; }
    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }
    public String getAdres() { return adres; }
    public void setAdres(String adres) { this.adres = adres; }
}
