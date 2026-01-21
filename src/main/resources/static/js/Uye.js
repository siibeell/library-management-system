// /js/Uye.js
const rol = localStorage.getItem("rol");
const uyeEmail = localStorage.getItem("uyeEmail");

if (rol !== "uye" || !uyeEmail) {
  location.href = "/login.html";
}

function toast(msg, ok = true) {
  const el = document.getElementById("toast");
  el.className = "toast " + (ok ? "ok" : "err");
  el.textContent = msg;
  el.style.display = "block";
  setTimeout(() => (el.style.display = "none"), 2200);
}

async function apiGet(url) {
  const res = await fetch(url);
  const text = await res.text();
  if (!res.ok) throw new Error(text || res.statusText);
  return text ? JSON.parse(text) : null;
}

function logout() {
  localStorage.removeItem("rol");
  localStorage.removeItem("uyeEmail");
  localStorage.removeItem("uye");
  location.href = "/login.html";
}

// ---------- Favoriler (localStorage) ----------
function favKey() {
  return `favBooks:${localStorage.getItem("uyeEmail") || "guest"}`;
}

function loadFavIds() {
  try { return new Set(JSON.parse(localStorage.getItem(favKey()) || "[]")); }
  catch { return new Set(); }
}

function saveFavIds(set) {
  localStorage.setItem(favKey(), JSON.stringify([...set]));
}

let favIds = loadFavIds();

function toggleFav(id) {
  if (favIds.has(id)) favIds.delete(id);
  else favIds.add(id);

  saveFavIds(favIds);

  renderKitaplar(document.getElementById("kitapSearch").value || "");
  renderFavoriler(document.getElementById("favSearch").value || "");
}

// ---------- Tab sistemi ----------
function showTab(name) {
  document.querySelectorAll(".page").forEach(p => p.style.display = "none");
  document.getElementById("page-" + name).style.display = "block";
  document.querySelectorAll(".tab").forEach(t => t.classList.remove("active"));
  document.querySelector(`.tab[data-tab="${name}"]`).classList.add("active");
}

// ---------- Kitaplar ----------
let kitaplar = [];

function renderKitaplar(q = "") {
  const tbody = document.querySelector("#kitapTable tbody");
  tbody.innerHTML = "";
  const s = q.trim().toLowerCase();

  const rows = !s ? kitaplar : kitaplar.filter(k => {
    const konumText = k.konum
      ? `${k.konum.rafKodu ?? ""} kat:${k.konum.katNo ?? ""} sıra:${k.konum.sira ?? ""}`
      : "";
    const yayText = k.yayinevi ? (k.yayinevi.ad ?? "") : "";
    const hay = [k.kitapId, k.baslik, k.yayinYili, k.durum, konumText, yayText].join(" ").toLowerCase();
    return hay.includes(s);
  });

  for (const k of rows) {
    const konumText = k.konum
      ? `${k.konum.rafKodu ?? "-"} / Kat:${k.konum.katNo ?? "-"} / Sıra:${k.konum.sira ?? "-"}`
      : "-";
    const yayText = k.yayinevi ? (k.yayinevi.ad ?? "") : "-";

    const isFav = favIds.has(k.kitapId);

    const tr = document.createElement("tr");
    tr.innerHTML = `
      <td>${k.kitapId ?? ""}</td>
      <td>${k.baslik ?? ""}</td>
      <td>${k.yayinYili ?? ""}</td>
      <td>${k.durum ?? ""}</td>
      <td>${konumText}</td>
      <td>${yayText}</td>
      <td>
        <button class="star-btn ${isFav ? "on" : ""}" title="Favori" data-id="${k.kitapId}">
          ★
        </button>
      </td>
    `;
    tbody.appendChild(tr);
  }
}

async function loadKitaplar() {
  kitaplar = await apiGet("/api/kitaplar");
  renderKitaplar(document.getElementById("kitapSearch").value || "");
  renderFavoriler(document.getElementById("favSearch").value || "");
}

// ---------- Favoriler ----------
function renderFavoriler(filter = "") {
  const tbody = document.querySelector("#favTable tbody");
  tbody.innerHTML = "";
  const q = filter.trim().toLowerCase();

  const favBooks = kitaplar.filter(k => favIds.has(k.kitapId));

  const rows = !q ? favBooks : favBooks.filter(k => {
    const konumText = k.konum
      ? `${k.konum.rafKodu ?? ""} kat:${k.konum.katNo ?? ""} sıra:${k.konum.sira ?? ""}`
      : "";
    const yayText = k.yayinevi ? (k.yayinevi.ad ?? "") : "";
    const hay = [k.kitapId, k.baslik, k.yayinYili, k.durum, konumText, yayText].join(" ").toLowerCase();
    return hay.includes(q);
  });

  for (const k of rows) {
    const konumText = k.konum
      ? `${k.konum.rafKodu ?? "-"} / Kat:${k.konum.katNo ?? "-"} / Sıra:${k.konum.sira ?? "-"}`
      : "-";
    const yayText = k.yayinevi ? (k.yayinevi.ad ?? "") : "-";

    const tr = document.createElement("tr");
    tr.innerHTML = `
      <td>${k.kitapId ?? ""}</td>
      <td>${k.baslik ?? ""}</td>
      <td>${k.yayinYili ?? ""}</td>
      <td>${k.durum ?? ""}</td>
      <td>${konumText}</td>
      <td>${yayText}</td>
      <td>
        <button class="star-btn on" title="Favoriden çıkar" data-id="${k.kitapId}">
          ★
        </button>
      </td>
    `;
    tbody.appendChild(tr);
  }
}

// ---------- INIT ----------
async function init() {
  document.getElementById("btn-logout").addEventListener("click", logout);
  document.getElementById("btn-kitap-refresh").addEventListener("click", loadKitaplar);

  document.getElementById("kitapSearch").addEventListener("input", (e) => {
    renderKitaplar(e.target.value);
  });

  document.getElementById("favSearch").addEventListener("input", (e) => {
    renderFavoriler(e.target.value);
  });

  // ⭐ event delegation (bir kere)
  document.getElementById("kitapTable").addEventListener("click", (e) => {
    const btn = e.target.closest(".star-btn");
    if (!btn) return;
    toggleFav(Number(btn.dataset.id));
  });

  document.getElementById("favTable").addEventListener("click", (e) => {
    const btn = e.target.closest(".star-btn");
    if (!btn) return;
    toggleFav(Number(btn.dataset.id));
  });

  // tab click
  document.querySelectorAll(".tab").forEach(t => {
    t.addEventListener("click", () => {
      const tab = t.dataset.tab;
      showTab(tab);
      if (tab === "favoriler") {
        renderFavoriler(document.getElementById("favSearch").value || "");
      }
    });
  });

  try {
    await loadKitaplar();
  } catch (e) {
    toast("Hata: " + e.message, false);
  }
}

init();
