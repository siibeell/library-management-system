package com.kutuphane.kutuphane_web.repository;

import com.kutuphane.kutuphane_web.entity.KutuphaneGorevlisi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KutuphaneGorevlisiRepository extends JpaRepository<KutuphaneGorevlisi, Integer> {

    Optional<KutuphaneGorevlisi> findByEmail(String email);

}
