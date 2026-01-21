// gorevli.js (sadece gorevli.html ile uyumlu)

// küçük yardımcılar
function esc(s) {
  return (s ?? "").toString()
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;");
}

async function fetchJson(url, opt) {
  const res = await fetch(url, opt);
  if (!res.ok) throw new Error(`${url} -> ${res.status} ${await res.text()}`);
  return await res.json();
}

// sekme/sayfa geçişi (gorevli.html bunu çağırıyor)
window.showPage = function(name) {
  document.querySelectorAll(".page").forEach(p => p.style.display = "none");
  const page = document.getElementById("page-" + name);
  if (page) page.style.display = "block";

  document.querySelectorAll(".tab").forEach(t => t.classList.remove("active"));
  const tab = document.querySelector(`.tab[data-page="${name}"]`);
  if (tab) tab.classList.add("active");
};

// ✅ 1) Kitaplar
window.fetchKitaplar = async function() {
  const kitaplar = await fetchJson("/api/kitaplar");
  const tbody = document.getElementById("tbodyKitap");
  tbody.innerHTML = "";

  kitaplar.forEach(k => {
    tbody.innerHTML += `
      <tr>
        <td>${esc(k.kitapId)}</td>
        <td>${esc(k.baslik)}</td>
        <td>${esc(k.durum ?? "")}</td>
      </tr>`;
  });
};

// ✅ 2) Konumlar
window.fetchKonumlar = async function() {
  const konumlar = await fetchJson("/api/konumlar");
  const tbody = document.getElementById("tbodyKonum");
  tbody.innerHTML = "";

  konumlar.forEach(x => {
    tbody.innerHTML += `
      <tr>
        <td>${esc(x.konumId)}</td>
        <td>${esc(x.rafKodu ?? "")}</td>
        <td>${esc(x.katNo ?? "")}</td>
        <td>${esc(x.sira ?? "")}</td>
      </tr>`;
  });
};

// ✅ 3) Kitap İşlemler
window.fetchKitapIslemler = async function() {
  const islemler = await fetchJson("/api/kitapislemler"); // endpoint farklıysa burayı değiştir
  const tbody = document.getElementById("tbodyKitapIslem");
  tbody.innerHTML = "";

  islemler.forEach(x => {
    tbody.innerHTML += `
      <tr>
        <td>${esc(x.islemId)}</td>
        <td>${esc(x.kitapId ?? "")}</td>
        <td>${esc(x.islemTuru ?? "")}</td>
        <td>${esc(x.tarih ?? "")}</td>
      </tr>`;
  });
};

// ✅ 4) Cezalar
window.fetchCezalar = async function() {
  const cezalar = await fetchJson("/api/cezalar");
  const tbody = document.getElementById("tbodyCeza");
  tbody.innerHTML = "";

  cezalar.forEach(c => {
    tbody.innerHTML += `
      <tr>
        <td>${esc(c.cezaId)}</td>
        <td>${esc(c.cezaTuru ?? "")}</td>
        <td>${esc(c.cezaMiktar ?? "")}</td>
        <td>${esc(c.kullaniciId ?? "")}</td>
      </tr>`;
  });
};

// ✅ 5) Loglar
window.fetchLoglar = async function() {
  const loglar = await fetchJson("/api/logkayitlari"); // endpoint farklıysa burayı değiştir
  const tbody = document.getElementById("tbodyLog");
  tbody.innerHTML = "";

  loglar.forEach(l => {
    tbody.innerHTML += `
      <tr>
        <td>${esc(l.logId)}</td>
        <td>${esc(l.islem ?? "")}</td>
        <td>${esc(l.tarihSaat ?? "")}</td>
        <td>${esc(l.ipAdresi ?? "")}</td>
      </tr>`;
  });
};

// ilk açılış
document.addEventListener("DOMContentLoaded", async () => {
  try {
    window.showPage("kitaplar");
    await window.fetchKitaplar();
  } catch (e) {
    console.error(e);
    alert("Sayfa yüklenemedi: " + e.message);
  }
});
