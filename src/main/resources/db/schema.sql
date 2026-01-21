
DROP TABLE IF EXISTS kitap_yazar CASCADE;
DROP TABLE IF EXISTS kitap_kategori CASCADE;
DROP TABLE IF EXISTS odunc_alma CASCADE;
DROP TABLE IF EXISTS log_kaydi CASCADE;
DROP TABLE IF EXISTS kitap_islem CASCADE;
DROP TABLE IF EXISTS kitap CASCADE;
DROP TABLE IF EXISTS duyuru CASCADE;
DROP TABLE IF EXISTS admin CASCADE;
DROP TABLE IF EXISTS kutuphane_gorevlisi CASCADE;
DROP TABLE IF EXISTS yazar CASCADE;
DROP TABLE IF EXISTS kategori CASCADE;
DROP TABLE IF EXISTS yayinevi CASCADE;
DROP TABLE IF EXISTS konum CASCADE;
DROP TABLE IF EXISTS ceza CASCADE;
DROP TABLE IF EXISTS bildirim CASCADE;
DROP TABLE IF EXISTS uye CASCADE;


CREATE TABLE uye (
  kullanici_id SERIAL PRIMARY KEY,
  isim VARCHAR(100) NOT NULL,
  soyisim VARCHAR(100) NOT NULL,
  email VARCHAR(150) UNIQUE NOT NULL,
  adres VARCHAR(255),
  telefon VARCHAR(20),
  sifre VARCHAR(255) NOT NULL
);



CREATE TABLE bildirim (
  bildirim_id SERIAL PRIMARY KEY,
  tarih DATE NOT NULL,
  mesaj TEXT NOT NULL,
  kullanici_id INT NOT NULL,
  CONSTRAINT fk_bildirim_uye
    FOREIGN KEY (kullanici_id) REFERENCES uye(kullanici_id)
);



CREATE TABLE ceza (
  ceza_id SERIAL PRIMARY KEY,
  ceza_turu VARCHAR(100),
  gun_sayisi INT,
  ceza_miktar DECIMAL(10,2),
  kullanici_id INT NOT NULL,
  CONSTRAINT fk_ceza_uye
    FOREIGN KEY (kullanici_id) REFERENCES uye(kullanici_id)
);



CREATE TABLE konum (
  konum_id SERIAL PRIMARY KEY,
  raf_kodu VARCHAR(50),
  kat_no VARCHAR(50),
  sira VARCHAR(50)
);




CREATE TABLE yayinevi (
  yayinevi_id SERIAL PRIMARY KEY,
  ad VARCHAR(150) NOT NULL,
  email VARCHAR(150),
  telefon VARCHAR(20),
  adres VARCHAR(255)
);



CREATE TABLE kategori (
  kategori_id SERIAL PRIMARY KEY,
  kategori_adi VARCHAR(100) NOT NULL
);



CREATE TABLE yazar (
  yazar_id SERIAL PRIMARY KEY,
  ad VARCHAR(100) NOT NULL,
  soyad VARCHAR(100) NOT NULL,
  ulke VARCHAR(100)
);



CREATE TABLE kutuphane_gorevlisi (
  gorevli_id SERIAL PRIMARY KEY,
  isim VARCHAR(100) NOT NULL,
  soyisim VARCHAR(100),
  email VARCHAR(150) UNIQUE NOT NULL,
  adres VARCHAR(255),
  telefon VARCHAR(20),
  sifre VARCHAR(255) NOT NULL
);



CREATE TABLE admin (
  admin_id SERIAL PRIMARY KEY,
  isim VARCHAR(100) NOT NULL,
  soyisim VARCHAR(100),
  email VARCHAR(150) UNIQUE NOT NULL,
  adres VARCHAR(255),
  telefon VARCHAR(20),
  sifre VARCHAR(255) NOT NULL
);



CREATE TABLE duyuru (
  duyuru_id SERIAL PRIMARY KEY,
  baslik VARCHAR(255) NOT NULL,
  icerik TEXT NOT NULL,
  yayin_tarihi DATE,
  admin_id INT NOT NULL,
  CONSTRAINT fk_duyuru_admin
    FOREIGN KEY (admin_id) REFERENCES admin(admin_id)
);



CREATE TABLE kitap (
  kitap_id SERIAL PRIMARY KEY,
  baslik VARCHAR(255) NOT NULL,
  yayin_yili INT,
  durum VARCHAR(50),
  konum_id INT NOT NULL,
  yayinevi_id INT NOT NULL,
  CONSTRAINT fk_kitap_konum
    FOREIGN KEY (konum_id) REFERENCES konum(konum_id),
  CONSTRAINT fk_kitap_yayinevi
    FOREIGN KEY (yayinevi_id) REFERENCES yayinevi(yayinevi_id)
);


CREATE TABLE kitap_kategori (
  kitap_id INT NOT NULL,
  kategori_id INT NOT NULL,
  PRIMARY KEY (kitap_id, kategori_id),
  CONSTRAINT fk_kk_kitap
    FOREIGN KEY (kitap_id) REFERENCES kitap(kitap_id) ON DELETE CASCADE,
  CONSTRAINT fk_kk_kategori
    FOREIGN KEY (kategori_id) REFERENCES kategori(kategori_id)
);



CREATE TABLE odunc_alma (
  odunc_id SERIAL PRIMARY KEY,
  kullanici_id INT NOT NULL,
  kitap_id INT NOT NULL,
  odunc_alma_tarihi DATE NOT NULL,
  teslim_tarihi DATE,
  iade_tarihi DATE,
  CONSTRAINT fk_odunc_uye
    FOREIGN KEY (kullanici_id) REFERENCES uye(kullanici_id),
  CONSTRAINT fk_odunc_kitap
    FOREIGN KEY (kitap_id) REFERENCES kitap(kitap_id) ON DELETE CASCADE
);



CREATE TABLE kitap_islem (
  islem_id SERIAL PRIMARY KEY,
  kitap_id INT NOT NULL,
  gorevli_id INT NOT NULL,
  islem_turu VARCHAR(100) NOT NULL,
  tarih DATE NOT NULL,
  CONSTRAINT fk_islem_kitap
    FOREIGN KEY (kitap_id) REFERENCES kitap(kitap_id) ON DELETE CASCADE,
  CONSTRAINT fk_islem_gorevli
    FOREIGN KEY (gorevli_id) REFERENCES kutuphane_gorevlisi(gorevli_id)
);




CREATE TABLE log_kaydi (
  log_id SERIAL PRIMARY KEY,
  gorevli_id INT NOT NULL,
  tarih_saat TIMESTAMP NOT NULL,
  ip_adresi VARCHAR(50),
  islem VARCHAR(255),
  CONSTRAINT fk_log_gorevli
    FOREIGN KEY (gorevli_id) REFERENCES kutuphane_gorevlisi(gorevli_id)
);



CREATE TABLE kitap_yazar (
  kitap_id INT NOT NULL,
  yazar_id INT NOT NULL,
  PRIMARY KEY (kitap_id, yazar_id),
  CONSTRAINT fk_ky_kitap
    FOREIGN KEY (kitap_id) REFERENCES kitap(kitap_id) ON DELETE CASCADE,
  CONSTRAINT fk_ky_yazar
    FOREIGN KEY (yazar_id) REFERENCES yazar(yazar_id) ON DELETE CASCADE
);


ALTER TABLE kitap
  ADD CONSTRAINT chk_kitap_durum
  CHECK (durum IN ('Mevcut','Ödünçte','Kayıp','Bakımda'));

CREATE UNIQUE INDEX IF NOT EXISTS ux_odunc_aktif_kitap
ON odunc_alma(kitap_id)
WHERE iade_tarihi IS NULL;;
