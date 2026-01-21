-- odunc_id ve ceza_id için sequence (PK SERIAL değil)
CREATE SEQUENCE IF NOT EXISTS seq_odunc_id START 1000;
CREATE SEQUENCE IF NOT EXISTS seq_ceza_id  START 1000;

-- 1) Ödünç verme prosedürü
CREATE OR REPLACE PROCEDURE sp_odunc_ver(
  p_kullanici_id INT,
  p_kitap_id INT,
  p_odunc_tarihi DATE DEFAULT CURRENT_DATE,
  p_gun_sayisi INT DEFAULT 14
)
LANGUAGE plpgsql
AS $$
DECLARE
  v_odunc_id INT;
BEGIN
  v_odunc_id := nextval('seq_odunc_id');

  INSERT INTO odunc_alma(odunc_id, kullanici_id, kitap_id, odunc_alma_tarihi, teslim_tarihi, iade_tarihi)
  VALUES (
    v_odunc_id,
    p_kullanici_id,
    p_kitap_id,
    p_odunc_tarihi,
    p_odunc_tarihi + (p_gun_sayisi || ' day')::INTERVAL,
    NULL
  );

  -- kitap durumunu set etmeye gerek yok (trigger yapıyor) ama ekstra güvenlik:
  UPDATE kitap SET durum='Ödünçte' WHERE kitap_id=p_kitap_id;

END;
$$;


-- 2) İade alma prosedürü + gecikme cezası
CREATE OR REPLACE PROCEDURE sp_iade_al(
  p_odunc_id INT,
  p_iade_tarihi DATE DEFAULT CURRENT_DATE,
  p_gunluk_ceza NUMERIC(10,2) DEFAULT 5.00
)
LANGUAGE plpgsql
AS $$
DECLARE
  v_teslim DATE;
  v_kullanici INT;
  v_kitap INT;
  v_gecikme_gun INT;
  v_ceza_id INT;
  v_tutar NUMERIC(10,2);
BEGIN
  SELECT teslim_tarihi, kullanici_id, kitap_id
  INTO v_teslim, v_kullanici, v_kitap
  FROM odunc_alma
  WHERE odunc_id = p_odunc_id;

  IF v_teslim IS NULL THEN
    RAISE EXCEPTION 'Ödünç kaydı bulunamadı: %', p_odunc_id;
  END IF;

  -- iade işlemi
  UPDATE odunc_alma
  SET iade_tarihi = p_iade_tarihi
  WHERE odunc_id = p_odunc_id;

  -- kitap durumu (trigger zaten yapıyor)
  UPDATE kitap SET durum='Mevcut' WHERE kitap_id=v_kitap;

  -- gecikme varsa ceza
  v_gecikme_gun := (p_iade_tarihi - v_teslim);
  IF v_gecikme_gun > 0 THEN
    v_tutar := (v_gecikme_gun::NUMERIC) * p_gunluk_ceza;
    v_ceza_id := nextval('seq_ceza_id');

    INSERT INTO ceza(ceza_id, ceza_turu, gun_sayisi, ceza_miktar, kullanici_id)
    VALUES (v_ceza_id, 'Gecikme', v_gecikme_gun, v_tutar, v_kullanici);
    -- ceza trigger'ı otomatik bildirim oluşturur
  END IF;

END;
$$;
