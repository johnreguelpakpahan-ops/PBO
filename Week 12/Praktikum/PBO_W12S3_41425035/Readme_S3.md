 1. Tulis Kebutuhan (Requirement)

Tujuan: Menentukan apa yang harus benar sebelum memeriksa kode buatan AI.

Dari soal ToysRent saya menurunkan kebutuhan fungsional dan, yang lebih penting untuk audit, skenario kritis (hal yang paling merugikan bila salah).

| No. | Kebutuhan dari soal | Skenario kritis yang harus diuji |
| --- | --- | --- |
| 1 | Satu barang fisik hanya bisa dipegang satu penyewa pada satu waktu | Banyak anggota memesan barang yang sama serentak → hanya satu yang berhasil |
| 2 | Harga sewa & royalti berbeda per level (Bronze/Silver/Gold) | Harga benar per level; tarif belum diatur / lama sewa ≤ 0 ditolak |
| 3 | Level naik karena poin; batas poin dapat diubah manajemen | Tepat di batas (99/100, 299/300); poin tidak hilang saat diakses banyak thread |
| 4 | Status pemesanan & status barang pesanan punya alur | Status tidak boleh loncat; pesanan batal tidak hidup lagi; barang dilepas saat batal |
| 5 | Pengembalian bisa bertahap per barang | Status pesanan baru selesai saat semua barang kembali; tidak bisa kembali dua kali |
| 6 | Nama item unik; nomor resi unik | Duplikat ditolak, juga saat didaftarkan serentak |
| 7 | Hanya yang sedang/pernah menyewa boleh me-review | Orang lain & pesanan yang dibatalkan tidak boleh me-review |
| 8 | Chat & master data disimpan di sistem | Simpan–muat kembali utuh (termasuk newline/emoji); file hilang/rusak/terpotong tidak membuat program crash |
| 9 | ID pesanan/barang diberikan otomatis | Tidak ada ID kembar walau dibuat dari banyak thread |

Hasil: Daftar skenario di atas menjadi dasar ceklis audit (langkah 2) dan isi JUnit (langkah 4).

 2. Baca Draf (Code Review)

Tujuan: Membaca kode AI baris demi baris, mencocokkan dengan kebutuhan, dan mencatat temuan — bukan hanya memeriksa "bisa dikompilasi".

Draf dari sesi 2 terlihat benar dan berjalan, tetapi review menemukan masalah berikut:

| No. | Temuan pada draf AI | Dampak | Perbaikan |
| --- | --- | --- | --- |
| 1 | Race condition (kritis): DetailPemesanan memeriksa status == TERSEDIA, tetapi status baru diubah ke DISEWA di Pemesanan.tambahDetail (check-then-act terpisah) | Dua anggota bisa menyewa barang yang sama bersamaan (double booking) | Barang.reservasi() — periksa + ubah dalam satu blok synchronized |
| 2 | ID memakai static int ...++ (Barang, Pemesanan) | ID kembar bila dibuat paralel | AtomicInteger.getAndIncrement() |
| 3 | setStatus() bebas pada Pemesanan | Pesanan BATAL bisa loncat ke SUDAH_DIKEMBALIKAN | State machine StatusPemesanan.bolehKe() + ubahStatus() melempar StatusTidakValidException |
| 4 | "Nama item unik" hanya berupa komentar; resi tidak dicek | Data ganda masuk sistem | daftarkanItem() & daftarResi (atomik) → DataDuplikatException |
| 5 | Barang terkunci walau pemesanan gagal / ditolak | Barang "hilang" dari katalog | Validasi & hitung harga dulu, kunci barang terakhir; lepas() saat batal/ditolak |
| 6 | Review menganggap barang pada pesanan BATAL sebagai "pernah menyewa" | Review palsu lolos | Detail berstatus BATAL dikecualikan |
| 7 | Poin tidak pernah bertambah di alur mana pun | Level anggota tidak pernah naik (melanggar soal) | POIN_PER_PEKAN ditambahkan saat barang selesai dikembalikan |
| 8 | selesaikanPengembalian tanpa cek status | Pengembalian ganda / sebelum barang dikirim | Hanya sah saat DALAM_MASA_SEWA |
| 9 | Tidak ada validasi Pengguna (nama kosong, email asal) dan Chat boleh pengirim null | Data sampah / NPE di tempat lain | Validasi di constructor |
| 10 | ArrayList dipakai bersama banyak thread; poin += x tidak atomik | Data hilang/rusak | CopyOnWriteArrayList, ConcurrentHashMap, synchronized |
| 11 | pom.xml: exec.mainClass menunjuk class yang tidak ada, tanpa dependensi JUnit | exec:java gagal; tidak ada test | Diperbaiki + JUnit 5 & Surefire |
| 12 | README sesi 2 menyebut hasil test "Passed", padahal folder src/test kosong dan contoh buatBarang() tidak ada | Klaim tanpa bukti | Sekarang test benar-benar ada dan dijalankan (langkah 4–5) |

Selain itu, konsep OOP tetap diperiksa: inheritance (Pengguna → Anggota/Admin, TransaksiLogistik → Pengiriman/Pengembalian), abstract class (Pengguna, TransaksiLogistik), polymorphism (getPeran(), getJenisTransaksi()), encapsulation (daftar dikembalikan unmodifiable).

Hasil: 12 temuan; 1 dan 5 paling berbahaya karena tidak terlihat saat program dijalankan sekali saja.

 3. Jalankan dan Debug (Run and Debug)

Tujuan: Menjalankan program dan memeriksa perilaku nyata, termasuk jalur gagal.

Main kini terdiri dari tiga simulasi: alur utama (katalog → pesan → konfirmasi → bayar → kirim → sewa → kembali + simpan file), exception handling (6 kesalahan sengaja dipicu), dan multithreading (8 anggota berebut 1 barang).

Output aktual:


=== TOYSRENT: ALUR UTAMA ===
Andi - Anggota
Budi - Admin
ID Pesanan       : TR-0001
Total Harga Sewa : Rp40000.0
Ongkos           : Rp18000.0
Status Pesanan   : SUDAH_DIKEMBALIKAN
Barang           : Barang 1 - Rumah Lego [TERSEDIA]
Poin / Level     : 20 / Bronze
Chat terbaca dari file: 2 pesan

=== EXCEPTION HANDLING ===
[Duplikat] Nama item sudah terdaftar: stroller lipat
[Barang] Barang 2 tidak tersedia (status: DISEWA).
[Status] Status tidak boleh berpindah dari SEDANG_DIKONFIRMASI ke DALAM_MASA_SEWA.
[Review] Anggota belum pernah menyewa barang ini.
[Input] Nama lengkap wajib diisi.
[I/O] File tidak bisa dibaca: NoSuchFileException
[finally] blok pembersihan selalu dijalankan.

=== MULTITHREADING ===
Berhasil menyewa: 1, ditolak: 7 (seharusnya 1 dan 7)


Program juga menghasilkan folder output/ berisi chat.txt, laporan_TR-0001.txt, dan level.dat.

Catatan debugging: saat mengubah alur, pengiriman ditolak bila status pesanan belum SEDANG_DISIAPKAN, sehingga urutan di Main harus mengikuti state machine (bayar dulu, baru kirim). Ini menunjukkan alur sesi 2 sebenarnya melanggar aturan bisnis yang tidak pernah dicek.

 4. Tulis Test JUnit (Unit Testing)

Tujuan: Membuktikan setiap skenario kritis di langkah 1 dengan test otomatis.

| File test | Yang diuji |
| --- | --- |
| BarangTest | Harga Bronze/Silver/Gold, royalti, input tidak valid, reservasi()/lepas(), ID berurutan |
| AnggotaTest | Level di batas poin, poin negatif, ubah master level, alamat, validasi pengguna, polymorphism |
| PemesananTest | Total harga multi-barang, alur status, status loncat, batal melepas barang, pengembalian bertahap, ongkos, barang tidak terkunci bila gagal |
| ToysRentServiceTest | Item & resi unik, review sah/tidak sah, chat, daftar unmodifiable, kategori |
| PenyimpananDataTest | Simpan–muat chat (karakter khusus), master level biner, file tidak ada/rusak/terpotong, laporan (@TempDir) |
| ConcurrencyTest | 16 thread berebut 1 barang (diulang 20×), ID tak kembar, chat & poin tidak hilang, resi/nama item sama hanya diterima sekali |

Contoh test dan cara membuat thread dimulai serentak (CountDownLatch):

java
@RepeatedTest(20)
void barangSamaHanyaBisaDisewaSatuOrang() throws Exception {
    // 16 thread menunggu aba-aba, lalu serentak memesan barang yang sama
    ...
    assertEquals(1, berhasil.get(), "tepat satu anggota yang boleh mendapatkan barang");
}


Validasi kualitas test (mutation check): test konkurensi saya uji dengan menyuntikkan kembali bug draf AI (menghapus synchronized pada reservasi() + celah antara cek dan set). Hasilnya test gagal: 2–5 anggota sekaligus "berhasil" menyewa barang yang sama (expected: <1> but was: <4>). Jadi test ini benar-benar mampu menangkap bug yang tidak terlihat saat menjalankan Main satu kali.

 5. Perbaiki dan Uji Ulang (Fix and Retest)

Tujuan: Memperbaiki temuan, lalu membuktikan hasilnya dengan menjalankan ulang seluruh test.

Langkah:

1. Menjalankan test pada kode perbaikan.
2. Menyuntikkan bug lama untuk memastikan test benar-benar gagal bila bug ada (langkah 4).
3. Mengembalikan perbaikan dan menjalankan seluruh test lagi.
4. Mengulang seluruh suite 5 kali untuk memastikan tidak ada test yang flaky (khusus multithreading).

Hasil:

| Pemeriksaan | Hasil |
| --- | --- |
| Seluruh test, 5× berturut-turut | 87 berhasil, 0 gagal pada setiap pengulangan |
| Race condition dengan bug disuntikkan | Gagal (terdeteksi) |
| Race condition setelah perbaikan | Lulus 20/20 pengulangan |
| Main | Berjalan sampai selesai; hasil rebutan barang: 1 berhasil, 7 ditolak |

Keterbatasan yang saya sadari: (a) LevelKeanggotaan adalah enum sehingga nilai minimum poin bersifat global; test yang mengubahnya memulihkan nilai awal di @AfterEach. (b) Test konkurensi membuktikan ketiadaan bug pada percobaan yang dijalankan, bukan bukti matematis. (c) Poin per pekan (POIN_PER_PEKAN = 10) adalah asumsi saya karena soal membebaskan implementasi.

Kesimpulan audit: kode AI sesi 2 menghasilkan output yang tampak benar pada satu kali jalan, tetapi memuat bug konkurensi, aturan bisnis yang tidak ditegakkan, dan klaim pengujian tanpa bukti. Audit yang efektif memerlukan kebutuhan yang jelas, pembacaan kode, eksekusi, test otomatis, dan verifikasi bahwa test itu sendiri dapat gagal.
