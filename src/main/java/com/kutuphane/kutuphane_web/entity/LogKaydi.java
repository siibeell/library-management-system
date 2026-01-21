package com.kutuphane.kutuphane_web.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "log_kaydi")
public class LogKaydi {

    @Id
    @Column(name = "log_id")
    private Integer logId;

    // LOG_KAYDI (N) —— (1) KUTUPHANE_GOREVLISI
    @ManyToOne
    @JoinColumn(name = "gorevli_id", nullable = false)
    private KutuphaneGorevlisi gorevli;

    @Column(name = "tarih_saat")
    private LocalDateTime tarihSaat;

    @Column(name = "ip_adresi")
    private String ipAdresi;

    @Column(name = "islem")
    private String islem;

    // --- getter / setter ---

    public Integer getLogId() {
        return logId;
    }

    public void setLogId(Integer logId) {
        this.logId = logId;
    }

    public KutuphaneGorevlisi getGorevli() {
        return gorevli;
    }

    public void setGorevli(KutuphaneGorevlisi gorevli) {
        this.gorevli = gorevli;
    }

    public LocalDateTime getTarihSaat() {
        return tarihSaat;
    }

    public void setTarihSaat(LocalDateTime tarihSaat) {
        this.tarihSaat = tarihSaat;
    }

    public String getIpAdresi() {
        return ipAdresi;
    }

    public void setIpAdresi(String ipAdresi) {
        this.ipAdresi = ipAdresi;
    }

    public String getIslem() {
        return islem;
    }

    public void setIslem(String islem) {
        this.islem = islem;
    }
}
