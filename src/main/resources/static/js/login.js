async function login() {
  const btn = document.getElementById("btnLogin");
const btnText = document.getElementById("btnText");
const btnSpin = document.getElementById("btnSpin");
  const rol = document.getElementById("rol").value;
  const email = document.getElementById("email").value.trim();
  const sifre = document.getElementById("sifre").value;
  const msg = document.getElementById("loginMsg");

  msg.textContent = "";

  if (!rol || !email || !sifre) {
    msg.textContent = "Tüm alanları doldur";
    return;
  }

  let url = "";
  if (rol === "admin") url = "/api/adminler/login";
  if (rol === "uye") url = "/api/uyeler/login";
  if (rol === "gorevli") url = "/api/kutuphane-gorevlileri/login";
btn.disabled = true;
btnText.textContent = "Giriş yapılıyor...";
btnSpin.style.display = "inline-block";
const minWait = new Promise(r => setTimeout(r, 600));


  try {
    const res = await fetch(url, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email, sifre })
    });

    const data = await res.json(); // true/false veya obje
      await minWait; 

    const ok = (data === true) || (data && data.ok === true) || (data && data.email);
    if (!ok) {
      msg.textContent = "Hatalı giriş";
      return;
    }

    // ✅ Session kaydet
    localStorage.setItem("rol", rol);

    if (rol === "uye") {
      localStorage.setItem("uyeEmail", email);
      if (data && typeof data === "object") {
        localStorage.setItem("uye", JSON.stringify(data));
      }
    }

    // ✅ Tek yönlendirme (dosya adlarınla uyumlu)
    if (rol === "admin")   location.href = "/admin.html";
    if (rol === "uye")     location.href = "/Uye.html";
    if (rol === "gorevli") location.href = "/index.html"; // index.html değil
  } catch (e) {
    msg.textContent = "Sunucu hatası";
  }
  finally {
  btn.disabled = false;
  btnText.textContent = "Giriş Yap";
  btnSpin.style.display = "none";
}
}

// ✅ Slider (login fonksiyonunun DIŞINDA)
const slides = [
  "/img/goruntu.jpg",
  "/img/goruntu2.jpg",
  "/img/goruntu3.jpg",
  "/img/goruntu4.jpg"
];

let idx = 0;
const imgEl = document.getElementById("sliderImg");

function nextSlide() {
  idx = (idx + 1) % slides.length;

  imgEl.style.opacity = "0";
  setTimeout(() => {
    imgEl.src = slides[idx];
    imgEl.style.opacity = "1";
  }, 200);
}

if (imgEl) {
  setInterval(nextSlide, 1200); // ✅ 1 saniye
}

const roleInfo = document.getElementById("roleInfo");
const rolSel = document.getElementById("rol");

if (rolSel && roleInfo) {
  rolSel.addEventListener("change", (e) => {
    const r = e.target.value;
    if (r === "admin") roleInfo.textContent = "Sistemi yönetin, içerikleri kontrol edin";
    else if (r === "gorevli") roleInfo.textContent = "Kitap ve üyeleri yönetin";
    else if (r === "uye") roleInfo.textContent = "Kitapları görüntüleyin ve favorilere ekleyin";
    else roleInfo.textContent = "";
  });
}
const passInput = document.getElementById("sifre");
const togglePass = document.getElementById("togglePass");

if (passInput && togglePass) {
  togglePass.addEventListener("click", () => {
    const icon = togglePass.querySelector("i"); // <i> yi yakala
    if (!icon) return;

    if (passInput.type === "password") {
      passInput.type = "text";
      icon.classList.remove("fa-eye-slash");
      icon.classList.add("fa-eye");
    } else {
      passInput.type = "password";
      icon.classList.remove("fa-eye");
      icon.classList.add("fa-eye-slash");
    }
  });
}
