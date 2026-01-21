// Admin sayfası için minimal başlangıç
(async function adminInit() {
  // Varsayılan sayfa
  showPage('adminler');

  // Sadece adminle ilgili verileri çek
  await fetchAdminler();
  await fetchDuyurular();
  await fetchKategoriler();
  await fetchYazarlar();
})();
