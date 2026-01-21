-- 1) En çok ödünç alınan kitaplar
CREATE OR REPLACE FUNCTION fn_en_cok_odunc_kitap(limit_sayi INT DEFAULT 10)
RETURNS TABLE(
  kitap_id INT,
  baslik VARCHAR,
  odunc_sayisi BIGINT
) AS $$
BEGIN
  RETURN QUERY
  SELECT k.kitap_id, k.baslik, COUNT(*) AS odunc_sayisi
  FROM odunc_alma o
  JOIN kitap k ON k.kitap_id = o.kitap_id
  GROUP BY k.kitap_id, k.baslik
  ORDER BY COUNT(*) DESC
  LIMIT limit_sayi;
END;
$$ LANGUAGE plpgsql;


-- 2) Üyeye göre toplam ceza raporu
CREATE OR REPLACE FUNCTION fn_uye_ceza_ozet()
RETURNS TABLE(
  kullanici_id INT,
  isim VARCHAR,
  soyisim VARCHAR,
  toplam_ceza NUMERIC(12,2),
  ceza_adet BIGINT
) AS $$
BEGIN
  RETURN QUERY
  SELECT u.kullanici_id, u.isim, u.soyisim,
         COALESCE(SUM(c.ceza_miktar),0)::NUMERIC(12,2) AS toplam_ceza,
         COUNT(c.ceza_id) AS ceza_adet
  FROM uye u
  LEFT JOIN ceza c ON c.kullanici_id = u.kullanici_id
  GROUP BY u.kullanici_id, u.isim, u.soyisim
  ORDER BY toplam_ceza DESC;
END;
$$ LANGUAGE plpgsql;


-- 3) Aktif ödünçler (iade edilmemiş)
CREATE OR REPLACE FUNCTION fn_aktif_oduncler()
RETURNS TABLE(
  odunc_id INT,
  kullanici_id INT,
  uye_adsoyad TEXT,
  kitap_id INT,
  kitap_baslik VARCHAR,
  odunc_alma_tarihi DATE,
  teslim_tarihi DATE
) AS $$
BEGIN
  RETURN QUERY
  SELECT o.odunc_id,
         u.kullanici_id,
         (u.isim || ' ' || u.soyisim) AS uye_adsoyad,
         k.kitap_id,
         k.baslik,
         o.odunc_alma_tarihi,
         o.teslim_tarihi
  FROM odunc_alma o
  JOIN uye u ON u.kullanici_id = o.kullanici_id
  JOIN kitap k ON k.kitap_id = o.kitap_id
  WHERE o.iade_tarihi IS NULL
  ORDER BY o.odunc_alma_tarihi DESC;
END;
$$ LANGUAGE plpgsql;
