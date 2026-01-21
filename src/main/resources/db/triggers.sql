-- ========== 1) ODUNC_ALMA INSERT/UPDATE kuralları ==========

CREATE OR REPLACE FUNCTION trg_odunc_before_insert_fn()
RETURNS TRIGGER AS $$
DECLARE
  kitapDurum VARCHAR(50);
BEGIN
  SELECT durum INTO kitapDurum
  FROM kitap
  WHERE kitap_id = NEW.kitap_id;

  IF kitapDurum IS NULL THEN
    RAISE EXCEPTION 'Kitap bulunamadı: %', NEW.kitap_id;
  END IF;

  IF kitapDurum <> 'Mevcut' THEN
    RAISE EXCEPTION 'Kitap müsait değil. Durum: %', kitapDurum;
  END IF;

  -- teslim_tarihi boş gelirse 14 gün sonrası
  IF NEW.teslim_tarihi IS NULL THEN
    NEW.teslim_tarihi := NEW.odunc_alma_tarihi + INTERVAL '14 day';
  END IF;

  -- kitap durumunu ödünçte yap
  UPDATE kitap
  SET durum = 'Ödünçte'
  WHERE kitap_id = NEW.kitap_id;

  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS trg_odunc_before_insert ON odunc_alma;
CREATE TRIGGER trg_odunc_before_insert
BEFORE INSERT ON odunc_alma
FOR EACH ROW
EXECUTE FUNCTION trg_odunc_before_insert_fn();


-- İade tarihi set edilince kitap durumunu Mevcut yap
CREATE OR REPLACE FUNCTION trg_odunc_after_update_fn()
RETURNS TRIGGER AS $$
BEGIN
  IF (OLD.iade_tarihi IS NULL) AND (NEW.iade_tarihi IS NOT NULL) THEN
    UPDATE kitap
    SET durum = 'Mevcut'
    WHERE kitap_id = NEW.kitap_id;
  END IF;

  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS trg_odunc_after_update ON odunc_alma;
CREATE TRIGGER trg_odunc_after_update
AFTER UPDATE ON odunc_alma
FOR EACH ROW
EXECUTE FUNCTION trg_odunc_after_update_fn();


-- ========== 2) CEZA INSERT -> BILDIRIM otomatik ==========

-- Bildirim id üretmek için basit sequence (bildirim_id SERIAL değil)
CREATE SEQUENCE IF NOT EXISTS seq_bildirim_id START 1000;

CREATE OR REPLACE FUNCTION trg_ceza_after_insert_fn()
RETURNS TRIGGER AS $$
DECLARE
  yeni_bildirim_id INT;
  msg TEXT;
BEGIN
  yeni_bildirim_id := nextval('seq_bildirim_id');

  msg := 'Ceza eklendi. Tür: ' || COALESCE(NEW.ceza_turu,'-') ||
         ', Gün: ' || COALESCE(NEW.gun_sayisi,0) ||
         ', Tutar: ' || COALESCE(NEW.ceza_miktar,0);

  INSERT INTO bildirim(bildirim_id, tarih, mesaj, kullanici_id)
  VALUES (yeni_bildirim_id, CURRENT_DATE, msg, NEW.kullanici_id);

  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS trg_ceza_after_insert ON ceza;
CREATE TRIGGER trg_ceza_after_insert
AFTER INSERT ON ceza
FOR EACH ROW
EXECUTE FUNCTION trg_ceza_after_insert_fn();
