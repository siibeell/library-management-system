package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.entity.Admin;
import com.kutuphane.kutuphane_web.entity.Duyuru;
import com.kutuphane.kutuphane_web.repository.AdminRepository;
import com.kutuphane.kutuphane_web.repository.DuyuruRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/duyurular")
@CrossOrigin
public class DuyuruApi {

    private final DuyuruRepository duyuruRepo;
    private final AdminRepository adminRepo;

    public DuyuruApi(DuyuruRepository duyuruRepo, AdminRepository adminRepo) {
        this.duyuruRepo = duyuruRepo;
        this.adminRepo = adminRepo;
    }

    @GetMapping
    public List<DuyuruDto> liste() {
        return duyuruRepo.findAll().stream().map(DuyuruDto::from).toList();
    }

    @PostMapping
    public DuyuruDto ekle(@RequestBody DuyuruReq req) {
        Admin admin = adminRepo.findById(req.adminId)
                .orElseThrow(() -> new RuntimeException("Admin bulunamadı: " + req.adminId));

        Duyuru d = new Duyuru();
        d.setDuyuruId(req.duyuruId);
        d.setBaslik(req.baslik);
        d.setIcerik(req.icerik);
        d.setAdmin(admin);

        return DuyuruDto.from(duyuruRepo.save(d));
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Integer id) {
        duyuruRepo.deleteById(id);
    }

    // -------- DTO / REQ --------
    public static class DuyuruReq {
        public Integer duyuruId;
        public String baslik;
        public String icerik;
        public Integer adminId;
    }
    public static class DuyuruDto {
        public Integer duyuruId;
        public String baslik;
        public String icerik;
    
        public String yayinTarihi;   // ✅ EKLEDİK (String gönderelim)
        public Integer adminId;
        public String adminEmail;
    
        public static DuyuruDto from(Duyuru d) {
            DuyuruDto dto = new DuyuruDto();
            dto.duyuruId = d.getDuyuruId();
            dto.baslik = d.getBaslik();
            dto.icerik = d.getIcerik();
    
            // ✅ tarih
            dto.yayinTarihi = (d.getYayinTarihi() != null)
                    ? d.getYayinTarihi().toString()
                    : null;
    
            // ✅ admin
            if (d.getAdmin() != null) {
                dto.adminId = d.getAdmin().getAdminId();
                dto.adminEmail = d.getAdmin().getEmail();
            }
            return dto;
        }
    }
    
   
}
