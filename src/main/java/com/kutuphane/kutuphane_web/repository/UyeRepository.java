package com.kutuphane.kutuphane_web.repository;
import com.kutuphane.kutuphane_web.entity.Uye;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UyeRepository extends JpaRepository<Uye, Integer> {
    Optional<Uye> findByEmail(String email);
    
    boolean existsByEmail(String email);

}
