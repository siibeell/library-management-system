package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "kutuphane_gorevlisi")
public class KutuphaneGorevlisi {

    @Id
    @Column(name = "gorevli_id")
    private Integer gorevliId;

    @Column(name = "sifre", nullable = false)
    private String sifre;

    @Column(name = "isim", nullable = false)
    private String isim;

    @Column(name = "soyisim")
    private String soyisim;

    @Column(name = "email")
    private String email;

    @Column(name = "adres")
    private String adres;

    @Column(name = "telefon")
    private String telefon;

    // ---- getter / setter ----

    public Integer getGorevliId() {
        return gorevliId;
    }

    public void setGorevliId(Integer gorevliId) {
        this.gorevliId = gorevliId;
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

    public String getAdres() {
        return adres;
    }

    public void setAdres(String adres) {
        this.adres = adres;
    }

        public String getTelefon(){
        return telefon;
    }    

     public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
}
