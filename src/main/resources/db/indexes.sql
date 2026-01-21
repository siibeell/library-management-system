-- FK kolonlarına index (performans + hoca puanı)
CREATE INDEX IF NOT EXISTS ix_bildirim_kullanici ON bildirim(kullanici_id);
CREATE INDEX IF NOT EXISTS ix_ceza_kullanici ON ceza(kullanici_id);

CREATE INDEX IF NOT EXISTS ix_kitap_konum ON kitap(konum_id);
CREATE INDEX IF NOT EXISTS ix_kitap_yayinevi ON kitap(yayinevi_id);

CREATE INDEX IF NOT EXISTS ix_duyuru_admin ON duyuru(admin_id);

CREATE INDEX IF NOT EXISTS ix_kitap_kategori_kategori ON kitap_kategori(kategori_id);
CREATE INDEX IF NOT EXISTS ix_kitap_yazar_yazar ON kitap_yazar(yazar_id);

CREATE INDEX IF NOT EXISTS ix_odunc_uye ON odunc_alma(kullanici_id);
CREATE INDEX IF NOT EXISTS ix_odunc_kitap ON odunc_alma(kitap_id);
CREATE INDEX IF NOT EXISTS ix_odunc_tarih ON odunc_alma(odunc_alma_tarihi);

CREATE INDEX IF NOT EXISTS ix_kitap_islem_kitap ON kitap_islem(kitap_id);
CREATE INDEX IF NOT EXISTS ix_kitap_islem_gorevli ON kitap_islem(gorevli_id);
CREATE INDEX IF NOT EXISTS ix_log_gorevli ON log_kaydi(gorevli_id);
CREATE INDEX IF NOT EXISTS ix_log_tarih ON log_kaydi(tarih_saat);

-- Tekil + kısmi index (senin schema.sql içinde zaten var ama burada da dursun istersen)
-- CREATE UNIQUE INDEX IF NOT EXISTS ux_odunc_aktif_kitap
-- ON odunc_alma(kitap_id)
-- WHERE iade_tarihi IS NULL;
