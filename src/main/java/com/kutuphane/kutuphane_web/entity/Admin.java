package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;
import java.util.List;


@Entity
@Table(name = "admin")
public class Admin {

    @Id
    @Column(name = "admin_id")
    private Integer adminId;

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

    @Column(name = "email")
    private String email;

    // ADMIN (1) —— (N) DUYURU
    @OneToMany(mappedBy = "admin")
    private List<Duyuru> duyurular;

    // --- getter / setter ---
    public Integer getAdminId() {
        return adminId;
    }

    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    public String getAdres(){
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
