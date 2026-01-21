package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "duyuru")
public class Duyuru {

    @Id
    @Column(name = "duyuru_id")
    private Integer duyuruId;

    @Column(name = "baslik", nullable = false)
    private String baslik;

    @Column(name = "icerik", nullable = false)
    private String icerik;

    @Column(name = "yayin_tarihi")
    private LocalDate yayinTarihi;

    // DUYURU (N) —— (1) ADMIN
    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = false)
    private Admin admin;

    // --- getter / setter ---
    public Integer getDuyuruId() { return duyuruId; }
    public void setDuyuruId(Integer duyuruId) { this.duyuruId = duyuruId; }

    public String getBaslik() { return baslik; }
    public void setBaslik(String baslik) { this.baslik = baslik; }

    public String getIcerik() { return icerik; }
    public void setIcerik(String icerik) { this.icerik = icerik; }

    public LocalDate getYayinTarihi() { return yayinTarihi; }
    public void setYayinTarihi(LocalDate yayinTarihi) { this.yayinTarihi = yayinTarihi; }

    public Admin getAdmin() { return admin; }
    public void setAdmin(Admin admin) { this.admin = admin; }

    @PrePersist
    public void onCreate() {
        if (this.yayinTarihi == null)
            this.yayinTarihi = LocalDate.now();
    }
}
