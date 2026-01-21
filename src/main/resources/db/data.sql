-- =========================
-- 1) UYE
-- =========================
INSERT INTO uye (kullanici_id, isim, soyisim, email, adres, telefon, sifre) VALUES
(1, 'Ali',   'Yılmaz', 'ali@example.com',   'İstanbul', '05001112233', '1234'),
(2, 'Ayşe',  'Demir',  'ayse@example.com',  'Ankara',   '05002223344', 'abcd'),
(3, 'Mehmet','Kara',   'mehmet@example.com','İzmir',    '05003334455', 'pass'),
(4, 'Elif',  'Koç',    'elif@example.com',  'Bursa',    NULL,          'elif123');

-- =========================
-- 2) KONUM
-- =========================
INSERT INTO konum (konum_id, raf_kodu, kat_no, sira) VALUES
(1, 'A1', '1', '5'),
(2, 'B2', '2', '3'),
(3, 'C3', '3', '1');

-- =========================
-- 3) YAYINEVI
-- =========================
INSERT INTO yayinevi (yayinevi_id, ad, email, telefon, adres) VALUES
(1, 'Can Yayınları',           'info@canyayinlari.com',   '02123334455', 'İstanbul'),
(2, 'Pegasus',                'iletisim@pegasus.com',    '02129998877', 'Ankara'),
(3, 'İş Bankası Kültür Yay.', NULL,                      NULL,         'İstanbul');

-- =========================
-- 4) KATEGORI
-- =========================
INSERT INTO kategori (kategori_id, kategori_adi) VALUES
(1, 'Roman'),
(2, 'Bilim'),
(3, 'Tarih'),
(4, 'Çocuk');

-- =========================
-- 5) YAZAR
-- =========================
INSERT INTO yazar (yazar_id, ad, soyad, ulke) VALUES
(1, 'Sabahattin',    'Ali',     'Türkiye'),
(2, 'Paulo',         'Coelho',  'Brezilya'),
(3, 'Mustafa Kemal', 'Atatürk', 'Türkiye'),
(4, 'George',        'Orwell',  'İngiltere');

-- =========================
-- 6) KUTUPHANE_GOREVLISI
-- =========================
INSERT INTO kutuphane_gorevlisi (gorevli_id, isim, soyisim, email, adres, telefon, sifre) VALUES
(1, 'Fatma', 'Yılmaz', 'fatma@kutuphane.com', 'İstanbul', '05008887766', '1234'),
(2, 'Ahmet', 'Koç',    'ahmet@kutuphane.com', 'Ankara', '05007778899', 'abcd');

-- =========================
-- 7) ADMIN
-- =========================
INSERT INTO admin (admin_id, isim, soyisim, email, adres, telefon, sifre) VALUES
(1, 'Kemal',  'Yılmaz', 'kemal@admin.com', 'Ankara', '05001012020', '1234'),
(2, 'Zeynep', 'Koç', 'zeynep@admin.com', 'İstanbul', '05002023030', 'abcd');

-- =========================
-- 8) KITAP  (konum_id ve yayinevi_id FK)
-- =========================
INSERT INTO kitap (kitap_id, baslik, yayin_yili, durum, konum_id, yayinevi_id) VALUES
(1, 'Kürk Mantolu Madonna', 2010, 'Mevcut',  1, 1),
(2, 'Simyacı',              2005, 'Mevcut',  2, 2),
(3, 'Nutuk',                2018, 'Mevcut',  3, 3),
(4, '1984',                 2001, 'Ödünçte', 1, 1);

-- =========================
-- 9) BILDIRIM (uye FK)
-- =========================
INSERT INTO bildirim (bildirim_id, tarih, mesaj, kullanici_id) VALUES
(1, '2024-01-02', 'Kitap teslim tarihin yaklaşıyor.', 1),
(2, '2024-01-03', 'Ceza ödemen bulunmaktadır.',       2),
(3, '2024-01-05', 'Yeni duyuru yayımlandı.',          3);

-- =========================
-- 10) CEZA (uye FK)
-- (Sen örnek ceza verisi yazmamışsın; örnek olsun diye 2 satır koydum)
-- =========================
INSERT INTO ceza (ceza_id, ceza_turu, gun_sayisi, ceza_miktar, kullanici_id) VALUES
(1, 'Gecikme', 3, 15.00, 2),
(2, 'Hasar',   0, 50.00, 1);

-- =========================
-- 11) DUYURU (admin FK)
-- =========================
INSERT INTO duyuru (duyuru_id, baslik, icerik, yayin_tarihi, admin_id) VALUES
(1, 'Kütüphane Güncellemesi', 'Yeni kitaplar eklenmiştir.',        '2024-01-05', 1),
(2, 'Sömestr Tatili',         'Kütüphane 1 hafta kapalıdır.',      '2024-01-12', 2);

-- =========================
-- 12) KITAP_ISLEM (kitap + gorevli FK)
-- =========================
INSERT INTO kitap_islem (islem_id, kitap_id, gorevli_id, islem_turu, tarih) VALUES
(1, 1, 1, 'Yeni Kayıt',    '2024-01-10'),
(2, 2, 2, 'Yeni Kayıt',    '2024-01-11'),
(3, 4, 1, 'Odünç Verme',   '2024-01-15');

-- =========================
-- 13) LOG_KAYDI (gorevli FK)
-- =========================
INSERT INTO log_kaydi (log_id, gorevli_id, tarih_saat, ip_adresi, islem) VALUES
(1, 1, '2024-01-10 10:30:00', '192.168.1.10', 'Kitap ekleme'),
(2, 2, '2024-01-12 14:20:00', '192.168.1.11', 'Sisteme giriş'),
(3, 1, '2024-01-15 09:00:00', '192.168.1.10', 'Odünç verme');

-- =========================
-- 14) KITAP_KATEGORI (kitap + kategori FK)
-- =========================
INSERT INTO kitap_kategori (kitap_id, kategori_id) VALUES
(1, 1),
(2, 1),
(2, 2),
(3, 3),
(4, 1);

-- =========================
-- 15) ODUNC_ALMA (uye + kitap FK)
-- =========================
INSERT INTO odunc_alma (odunc_id, kullanici_id, kitap_id, odunc_alma_tarihi, teslim_tarihi, iade_tarihi) VALUES
(1, 1, 4, '2024-01-10', '2024-01-20', NULL),
(2, 2, 1, '2024-01-05', '2024-01-15', '2024-01-14'),
(3, 3, 2, '2024-01-08', '2024-01-18', NULL);

-- =========================
-- 16) KITAP_YAZAR
-- =========================
INSERT INTO kitap_yazar (kitap_id, yazar_id) VALUES
(1, 1), -- Kürk Mantolu Madonna → Sabahattin Ali
(2, 2), -- Simyacı → Paulo Coelho
(3, 3), -- Nutuk → Mustafa Kemal Atatürk
(4, 4); -- 1984 → George Orwell
