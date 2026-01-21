package com.kutuphane.kutuphane_web.repository;

import com.kutuphane.kutuphane_web.entity.Kitap;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KitapRepository extends JpaRepository<Kitap, Integer> {}
