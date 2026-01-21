let kitaplar = [];
let konumlar = [];
let yayinevleri = [];
let uyeler = [];
let kategoriler = [];
let yazarlar = [];
let adminler = [];
let duyurular = [];

// -------------------- UI --------------------
function setStatus(t) {
  document.getElementById("status").textContent = t;
}

function toast(msg, ok = true) {
  const el = document.getElementById("toast");
  el.className = "toast " + (ok ? "ok" : "err");
  el.textContent = msg;
  el.style.display = "block";
  setTimeout(() => (el.style.display = "none"), 2200);
}

function showPage(name) {
  document.querySelectorAll(".page").forEach(p => p.style.display = "none");
  document.getElementById("page-" + name).style.display = "block";
  document.querySelectorAll(".tab").forEach(t => t.classList.remove("active"));
  document.querySelector(`.tab[data-page="${name}"]`).classList.add("active");
}

function esc(s) {
  return (s ?? "").toString()
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;");
}

async function fetchJson(url, opt) {
  const res = await fetch(url, opt);
  const text = await res.text();          // ✅ önce text al
  if (!res.ok) throw new Error(text || res.statusText);

  if (!text) return null;                 // ✅ boş response (DELETE/204) sorun değil

  try { return JSON.parse(text); }        // ✅ JSON ise parse et
  catch { return text; }                  // ✅ değilse text döndür
}



// -------------------- FETCH --------------------
async function fetchKitaplar() {
  kitaplar = await fetchJson("/api/kitaplar");
  renderKitaplar();
}

async function fetchKonumlar() {
  konumlar = await fetchJson("/api/konumlar");
  renderKonumlar();
  fillKonumSelect();
}

async function fetchYayinevleri() {
  yayinevleri = await fetchJson("/api/yayinevleri");
  renderYayinevleri();
  fillYaySelect();
}

async function fetchUyeler() {
  uyeler = await fetchJson("/api/uyeler");
  renderUyeler();
}

async function fetchKategoriler() {
  kategoriler = await fetchJson("/api/kategoriler");
  renderKategoriler();
}

async function fetchYazarlar() {
  yazarlar = await fetchJson("/api/yazarlar");
  renderYazarlar();
}

async function fetchAdminler() {
  adminler = await fetchJson("/api/adminler");
  renderAdminler();
  fillDuyuruAdminSelect();
}

async function fetchDuyurular() {
  duyurular = await fetchJson("/api/duyurular");
  renderDuyurular();
}

// -------------------- SELECT --------------------
function fillKonumSelect() {
  const sel = document.getElementById("konumId");
  sel.innerHTML = `<option value="">Konum seç</option>`;
  konumlar.forEach(k => {
    sel.innerHTML += `<option value="${k.konumId}">
      ${k.konumId} | Raf:${k.rafKodu ?? "-"} Kat:${k.katNo ?? "-"} Sıra:${k.sira ?? "-"}
    </option>`;
  });
}

function fillYaySelect() {
  const sel = document.getElementById("yayineviId");
  sel.innerHTML = `<option value="">Yayınevi seç</option>`;
  yayinevleri.forEach(y => {
    sel.innerHTML += `<option value="${y.yayineviId}">
      ${y.yayineviId} - ${y.ad ?? ""}
    </option>`;
  });
}

function fillDuyuruAdminSelect() {
  const sel = document.getElementById("duyuruAdminId");
  sel.innerHTML = `<option value="">Admin seç</option>`;
  adminler.forEach(a => {
    sel.innerHTML += `<option value="${a.adminId}">
      ${a.adminId} - ${a.kullaniciAdi}
    </option>`;
  });
}

// -------------------- RENDER --------------------
function renderKitaplar() {
  const tbody = document.getElementById("tbodyKitap");
  tbody.innerHTML = "";

  const q = (document.getElementById("qKitap")?.value || "").toLowerCase().trim();

  const list = !q ? kitaplar : kitaplar.filter(k => {
    const konumText = k.konum
      ? `${k.konum.rafKodu ?? ""} kat:${k.konum.katNo ?? ""} sira:${k.konum.sira ?? ""}`
      : "";
    const yayText = k.yayinevi ? (k.yayinevi.ad ?? "") : "";

    const hay = [
      k.kitapId, k.baslik, k.yayinYili, k.durum, konumText, yayText
    ].join(" ").toLowerCase();

    return hay.includes(q);
  });

  list.forEach(k => {
    const konumText = k.konum
      ? `${k.konum.rafKodu ?? ""} / Kat:${k.konum.katNo ?? ""} / Sıra:${k.konum.sira ?? ""}`
      : "";

    const yayText = k.yayinevi ? (k.yayinevi.ad ?? "") : "";

    tbody.innerHTML += `
      <tr>
        <td>${esc(k.kitapId)}</td>
        <td>${esc(k.baslik)}</td>
        <td>${esc(k.yayinYili ?? "")}</td>
        <td>${esc(k.durum ?? "")}</td>
        <td>${esc(konumText)}</td>
        <td>${esc(yayText)}</td>
        <td><button class="danger" onclick="kitapSil(${k.kitapId})">Sil</button></td>
      </tr>`;
  });
}



function renderKonumlar() {
  const tbody = document.getElementById("tbodyKonum");
  tbody.innerHTML = "";

  const q = (document.getElementById("qKonum")?.value || "").toLowerCase().trim();
  const list = Array.isArray(konumlar) ? konumlar : [];

  const filtered = !q ? list : list.filter(k => {
    const hay = [k.konumId, k.rafKodu, k.katNo, k.sira].join(" ").toLowerCase();
    return hay.includes(q);
  });

  filtered.forEach(k => {
    tbody.innerHTML += `
      <tr>
        <td>${k.konumId}</td>
        <td>${esc(k.rafKodu ?? "")}</td>
        <td>${esc(k.katNo ?? "")}</td>
        <td>${esc(k.sira ?? "")}</td>
        <td><button class="danger" onclick="konumSil(${k.konumId})">Sil</button></td>
      </tr>`;
  });
}


function renderYayinevleri() {
  const tbody = document.getElementById("tbodyYay");
  tbody.innerHTML = "";

  const q = (document.getElementById("qYay")?.value || "").toLowerCase().trim();
  const list = Array.isArray(yayinevleri) ? yayinevleri : [];

  const filtered = !q ? list : list.filter(y => {
    const hay = [y.yayineviId, y.ad, y.email, y.telefon, y.adres].join(" ").toLowerCase();
    return hay.includes(q);
  });

  filtered.forEach(y => {
    tbody.innerHTML += `
      <tr>
        <td>${y.yayineviId}</td>
        <td>${esc(y.ad ?? "")}</td>
        <td>${esc(y.email ?? "")}</td>
        <td>${esc(y.telefon ?? "")}</td>
        <td>${esc(y.adres ?? "")}</td>
        <td><button class="danger" onclick="yayineviSil(${y.yayineviId})">Sil</button></td>
      </tr>`;
  });
}


function renderUyeler() {
  const tbody = document.getElementById("tbodyUye");
  tbody.innerHTML = "";

  const q = (document.getElementById("qUye")?.value || "").toLowerCase().trim();
  const list = Array.isArray(uyeler) ? uyeler : [];

  const filtered = !q ? list : list.filter(u => {
    const hay = [u.kullaniciId, u.isim, u.soyisim, u.email, u.telefon, u.adres].join(" ").toLowerCase();
    return hay.includes(q);
  });

  filtered.forEach(u => {
    tbody.innerHTML += `
      <tr>
        <td>${u.kullaniciId}</td>
        <td>${esc(u.isim ?? "")}</td>
        <td>${esc(u.soyisim ?? "")}</td>
        <td>${esc(u.email ?? "")}</td>
        <td>${esc(u.telefon ?? "")}</td>
        <td>${esc(u.adres ?? "")}</td>
        <td><button class="danger" onclick="uyeSil(${u.kullaniciId})">Sil</button></td>
      </tr>`;
  });
}


function renderKategoriler() {
  const tbody = document.getElementById("katTbody");
  tbody.innerHTML = "";
  kategoriler.forEach(k => {
    tbody.innerHTML += `
      <tr>
        <td>${k.kategoriId}</td>
        <td>${esc(k.kategoriAdi)}</td>
        <td><button class="danger" onclick="kategoriSil(${k.kategoriId})">Sil</button></td>
      </tr>`;
  });
}

function renderYazarlar() {
  const tbody = document.getElementById("yazTbody");
  tbody.innerHTML = "";
  yazarlar.forEach(y => {
    tbody.innerHTML += `
      <tr>
        <td>${y.yazarId}</td>
        <td>${esc(y.ad)} ${esc(y.soyad)}</td>
        <td>${esc(y.ulke ?? "")}</td>
        <td><button class="danger" onclick="yazarSil(${y.yazarId})">Sil</button></td>
      </tr>`;
  });
}

function renderAdminler() {
  const tbody = document.getElementById("tbodyAdmin");
  tbody.innerHTML = "";

  const q = (document.getElementById("qAdmin")?.value || "").toLowerCase().trim();
  const list = Array.isArray(adminler) ? adminler : [];

  const filtered = !q ? list : list.filter(a => {
    const hay = [a.adminId, a.kullaniciAdi, a.isim, a.soyisim, a.email].join(" ").toLowerCase();
    return hay.includes(q);
  });

  filtered.forEach(a => {
    tbody.innerHTML += `
      <tr>
        <td>${a.adminId}</td>
        <td>${esc(a.kullaniciAdi ?? "")}</td>
        <td>${esc(a.isim ?? "")}</td>
        <td>${esc(a.soyisim ?? "")}</td>
        <td>${esc(a.email ?? "")}</td>
        <td><button class="danger" onclick="adminSil(${a.adminId})">Sil</button></td>
      </tr>`;
  });
}

function renderDuyurular() {
  const tbody = document.getElementById("tbodyDuyuru");
  if (!tbody) return;
  tbody.innerHTML = "";

  const q = (document.getElementById("qDuyuru")?.value || "").toLowerCase().trim();
  const list = Array.isArray(duyurular) ? duyurular : [];

  const filtered = !q ? list : list.filter(d => {
    const hay = [d.duyuruId, d.baslik, d.icerik, d.yayinTarihi, d.adminEmail, d.adminId].join(" ").toLowerCase();
    return hay.includes(q);
  });

  filtered.forEach(d => {
    tbody.innerHTML += `
      <tr>
        <td>${esc(d.duyuruId ?? "")}</td>
        <td>${esc(d.baslik ?? "")}</td>
        <td>${esc(d.icerik ?? "")}</td>
        <td>${esc(d.yayinTarihi ?? "-")}</td>
        <td>${esc(d.adminEmail ?? "-")}</td>
        <td><button class="danger" onclick="duyuruSil(${d.duyuruId})">Sil</button></td>
      </tr>`;
  });
}

// -------------------- CRUD: KITAPLAR --------------------
async function kitapEkle() {
  try {
    const body = {
      kitapId: Number(document.getElementById("kitapId").value),
      baslik: document.getElementById("baslik").value,
      yayinYili: document.getElementById("yayinYili").value ? Number(document.getElementById("yayinYili").value) : null,
      konumId: document.getElementById("konumId").value ? Number(document.getElementById("konumId").value) : null,
      yayineviId: document.getElementById("yayineviId").value ? Number(document.getElementById("yayineviId").value) : null
    };

    await fetchJson("/api/kitaplar", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });

    toast("Kitap eklendi ✅");
    await fetchKitaplar();
  } catch (e) {
    toast("Kitap eklenemedi: " + e.message, false);
  }
}

async function kitapSil(id) {
  try {
    await fetchJson(`/api/kitaplar/${id}`, { method: "DELETE" });
    toast("Kitap silindi ✅");
    await fetchKitaplar();
  } catch (e) {
    toast("Kitap silinemedi: " + e.message, false);
  }
}

// -------------------- CRUD: KONUMLAR --------------------
async function konumEkle() {
  try {
    const body = {
      konumId: Number(document.getElementById("konumIdNew").value),
      rafKodu: document.getElementById("rafKoduNew").value,
      katNo: document.getElementById("katNoNew").value ? Number(document.getElementById("katNoNew").value) : null,
      sira: document.getElementById("siraNew").value ? Number(document.getElementById("siraNew").value) : null
    };

    await fetchJson("/api/konumlar", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });

    toast("Konum eklendi ✅");
    await fetchKonumlar();
  } catch (e) {
    toast("Konum eklenemedi: " + e.message, false);
  }
}

async function konumSil(id) {
  try {
    await fetchJson(`/api/konumlar/${id}`, { method: "DELETE" });
    toast("Konum silindi ✅");
    await fetchKonumlar();
  } catch (e) {
    toast("Konum silinemedi: " + e.message, false);
  }
}

// -------------------- CRUD: YAYINEVLERI --------------------
async function yayineviEkle() {
  try {
    const body = {
      yayineviId: Number(document.getElementById("yayIdNew").value),
      ad: document.getElementById("yayAdNew").value,
      email: document.getElementById("yayEmailNew").value,
      telefon: document.getElementById("yayTelNew").value,
      adres: document.getElementById("yayAdresNew").value
    };

    await fetchJson("/api/yayinevleri", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });

    toast("Yayınevi eklendi ✅");
    await fetchYayinevleri();
  } catch (e) {
    toast("Yayınevi eklenemedi: " + e.message, false);
  }
}

async function yayineviSil(id) {
  try {
    await fetchJson(`/api/yayinevleri/${id}`, { method: "DELETE" });
    toast("Yayınevi silindi ✅");
    await fetchYayinevleri();
  } catch (e) {
    toast("Yayınevi silinemedi: " + e.message, false);
  }
}

// -------------------- CRUD: UYELER --------------------
async function uyeEkle() {
  try {
    const body = {
      kullaniciId: Number(document.getElementById("uyeId").value),
      isim: document.getElementById("uyeIsim").value,
      soyisim: document.getElementById("uyeSoyisim").value,
      email: document.getElementById("uyeEmail").value,
      telefon: document.getElementById("uyeTelefon").value,
      adres: document.getElementById("uyeAdres").value,
      sifre: document.getElementById("uyeSifre").value
    };

    await fetchJson("/api/uyeler", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });

    toast("Üye eklendi ✅");
    await fetchUyeler();
  } catch (e) {
    toast("Üye eklenemedi: " + e.message, false);
  }
}

async function uyeSil(id) {
  try {
    await fetchJson(`/api/uyeler/${id}`, { method: "DELETE" });
    toast("Üye silindi ✅");
    await fetchUyeler();
  } catch (e) {
    toast("Üye silinemedi: " + e.message, false);
  }
}

// -------------------- CRUD: KATEGORILER --------------------
async function kategoriEkle() {
  try {
    const body = {
      kategoriId: Number(document.getElementById("katId").value),
      kategoriAdi: document.getElementById("katAdi").value
    };

    await fetchJson("/api/kategoriler", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });

    toast("Kategori eklendi ✅");
    await fetchKategoriler();
  } catch (e) {
    toast("Kategori eklenemedi: " + e.message, false);
  }
}

async function kategoriSil(id) {
  try {
    await fetchJson(`/api/kategoriler/${id}`, { method: "DELETE" });
    toast("Kategori silindi ✅");
    await fetchKategoriler();
  } catch (e) {
    toast("Kategori silinemedi: " + e.message, false);
  }
}

// -------------------- CRUD: YAZARLAR --------------------
async function yazarEkle() {
  try {
    const body = {
      yazarId: Number(document.getElementById("yazId").value),
      ad: document.getElementById("yazAd").value,
      soyad: document.getElementById("yazSoyad").value,
      ulke: document.getElementById("yazUlke").value
    };

    await fetchJson("/api/yazarlar", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });

    toast("Yazar eklendi ✅");
    await fetchYazarlar();
  } catch (e) {
    toast("Yazar eklenemedi: " + e.message, false);
  }
}

async function yazarSil(id) {
  try {
    await fetchJson(`/api/yazarlar/${id}`, { method: "DELETE" });
    toast("Yazar silindi ✅");
    await fetchYazarlar();
  } catch (e) {
    toast("Yazar silinemedi: " + e.message, false);
  }
}

// -------------------- CRUD: ADMINLER --------------------
async function adminEkle() {
  try {
    const body = {
      adminId: Number(document.getElementById("adminId").value),
      kullaniciAdi: document.getElementById("adminKullaniciAdi").value,
      sifre: document.getElementById("adminSifre").value,
      isim: document.getElementById("adminIsim").value,
      soyisim: document.getElementById("adminSoyisim").value,
      email: document.getElementById("adminEmail").value
    };

    await fetchJson("/api/adminler", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });

    toast("Admin eklendi ✅");
    await fetchAdminler();
  } catch (e) {
    toast("Admin eklenemedi: " + e.message, false);
  }
}

async function adminSil(id) {
  try {
    await fetchJson(`/api/adminler/${id}`, { method: "DELETE" });
    toast("Admin silindi ✅");
    await fetchAdminler();
  } catch (e) {
    toast("Admin silinemedi: " + e.message, false);
  }
}

// -------------------- CRUD: DUYURULAR --------------------
async function duyuruEkle() {
  try {
    const body = {
      duyuruId: Number(document.getElementById("duyuruId").value),
      baslik: document.getElementById("duyuruBaslik").value,
      icerik: document.getElementById("duyuruIcerik").value,
      adminId: document.getElementById("duyuruAdminId").value ? Number(document.getElementById("duyuruAdminId").value) : null
    };

    await fetchJson("/api/duyurular", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });

    toast("Duyuru eklendi ✅");
    await fetchDuyurular();
  } catch (e) {
    toast("Duyuru eklenemedi: " + e.message, false);
  }
}

async function duyuruSil(id) {
  try {
    await fetchJson(`/api/duyurular/${id}`, { method: "DELETE" });
    toast("Duyuru silindi ✅");
    await fetchDuyurular();
  } catch (e) {
    toast("Duyuru silinemedi: " + e.message, false);
  }
}



// -------------------- INIT --------------------
async function init() {
  await fetchKonumlar();
  await fetchYayinevleri();
  await fetchKitaplar();
  await fetchUyeler();
  await fetchKategoriler();
  await fetchYazarlar();
  await fetchAdminler();
  await fetchDuyurular();
}

init();
