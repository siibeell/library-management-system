package com.kutuphane.kutuphane_web.repository;

import com.kutuphane.kutuphane_web.entity.Duyuru;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DuyuruRepository extends JpaRepository<Duyuru, Integer> {

    // Admin'e göre duyurular
    List<Duyuru> findByAdmin_AdminId(Integer adminId);
}
