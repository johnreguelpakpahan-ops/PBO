

 1. Tulis Kebutuhan (Requirement)

Tujuan: Menentukan kebutuhan program sebelum memeriksa kode yang dibuat AI.

Dari soal ToysRent, kebutuhan utama:

1. Pengguna terdiri dari anggota dan admin; anggota dapat punya beberapa alamat dengan nama unik.
2. Anggota memiliki poin dan level Bronze, Silver, Gold (batas poin dapat diubah manajemen).
3. Barang memiliki harga sewa dan persentase royalti yang berbeda per level.
4. Anggota dapat memesan beberapa barang sekaligus dengan lama sewa berbeda-beda.
5. Pemesanan dan barang pesanan memiliki status.
6. Pengiriman dan pengembalian dapat bertahap, masing-masing milik tepat satu pemesanan.
7. Anggota dan admin berkomunikasi lewat chat.
8. Hanya anggota yang sedang/pernah menyewa yang boleh memberi review.
9. Nama item unik; nomor resi unik.

Hasil: Daftar kebutuhan menjadi acuan untuk membaca dan menilai kode AI.

 2. Baca Draf (Code Review)

Tujuan: Mencocokkan setiap class AI dengan kebutuhan, bukan hanya memastikan kode bisa dikompilasi.

| No. | Class | Pemeriksaan | Hasil |
| --- | --- | --- | --- |
| 1 | Pengguna | Abstract class dengan atribut umum dan getPeran() abstrak | Sesuai |
| 2 | Anggota | Poin, level dari batas poin, alamat unik per nama | Sesuai; poin tidak pernah bertambah dari proses sewa |
| 3 | Admin | Method konfirmasi pemesanan | Tidak memeriksa status sebelumnya |
| 4 | Kategori | Hierarki induk–sub kategori dengan level | Sesuai |
| 5 | Item | Nama, bahan, rentang usia, deskripsi, kategori | Keunikan nama hanya komentar |
| 6 | Barang | ID otomatis, status, tarif per level | ID static ++ tidak aman untuk banyak thread |
| 7 | Pemesanan / DetailPemesanan | Detail multi-barang, total harga, ongkos | Pemeriksaan dan penguncian barang terpisah |
| 8 | Pengiriman / Pengembalian | Resi, metode, tanggal, ongkos | Keunikan resi tidak dicek |
| 9 | Review | Hanya penyewa | Pesanan yang dibatalkan ikut dianggap "pernah menyewa" |
| 10 | ToysRentService | Orkestrasi alur | ArrayList biasa, pengembalian tanpa cek status |

Contoh potongan yang diperiksa:

java
public class Admin extends Pengguna {
    @Override public String getPeran() { return "Admin"; }
    public void konfirmasi(Pemesanan p) { p.setStatus(StatusPemesanan.MENUNGGU_PEMBAYARAN); }
}


Admin mewarisi Pengguna dan mengimplementasikan getPeran() (polymorphism). Namun konfirmasi memakai setStatus bebas sehingga pesanan berstatus apa pun bisa dikonfirmasi.

Hasil: Struktur OOP sudah sesuai, tetapi review menemukan celah aturan bisnis yang akan diperbaiki pada sesi 3.

 3. Jalankan dan Debug (Run and Debug)

Tujuan: Menjalankan program dan memeriksa perilaku nyata.

Langkah: buka project di NetBeans → jalankan Main.java (Run File) → periksa jendela Output.

Output aktual dari kode sesi 2:


=== TOYSRENT ===
Andi - Anggota
Budi - Admin
ID Pesanan       : TR-0001
Level Anggota    : Bronze
Barang           : Barang 1 - Rumah Lego [DISEWA]
Total Harga Sewa : Rp40000.0
Ongkos           : Rp10000.0
Status Pesanan   : MENUNGGU_PEMBAYARAN
Alamat           : Rumah: Jalan Del No. 10, Laguboti 22381
Pesan Admin      : Pesanan Anda sedang diproses.
Status Barang setelah kembali: TERSEDIA


Hasil dicocokkan dengan perhitungan manual: Bronze Rp20.000 × 2 pekan = Rp40.000 ✔; ongkos kirim Rp10.000 ✔; barang kembali TERSEDIA ✔.

Temuan saat menjalankan:
- Status pesanan berhenti di MENUNGGU_PEMBAYARAN, tetapi barang sudah "dikembalikan". Alur status tidak dipaksa berurutan.
- pom.xml mengarahkan exec.mainClass ke class PBO_W1202_41425035 yang tidak ada, sehingga mvn exec:java gagal; program hanya jalan lewat Run File di NetBeans.

Hasil: Program berjalan dan hitungan benar, tetapi simulasi satu kali jalan tidak membuktikan keamanan aturan bisnis.

 4. Tulis Test JUnit (Unit Testing)

Tujuan: Merencanakan pengujian otomatis atas kebutuhan di langkah 1.

Status sesi 2: belum ada unit test. src/test masih kosong dan pom.xml belum memiliki dependensi JUnit. Pada sesi ini hanya dirancang daftar skenario uji:

| No. | Skenario yang direncanakan | Hasil yang diharapkan |
| --- | --- | --- |
| 1 | Harga sewa Bronze / Silver / Gold | Rp20.000 / 15.000 / 10.000 per pekan |
| 2 | Tambah poin lalu cek level | Level naik di batas poin |
| 3 | Poin negatif | Ditolak |
| 4 | Memesan barang yang sudah disewa | Ditolak |
| 5 | Review oleh anggota yang belum menyewa | Ditolak |
| 6 | Status pesanan melompat | Ditolak |

Hasil: Skenario siap; implementasi JUnit 5, termasuk uji multithreading, dikerjakan pada sesi 3.

 5. Perbaiki dan Uji Ulang (Fix and Retest)

Tujuan: Mencatat perbaikan yang diperlukan dan memverifikasinya.

Perbaikan yang dilakukan pada sesi 2: menjalankan ulang Main setelah penyesuaian tarif contoh soal (Bronze 5%/Rp20.000, Silver 10%/Rp15.000, Gold 15%/Rp10.000) sampai output sesuai hitungan manual.

Masalah yang ditemukan tetapi belum diperbaiki (daftar kerja sesi 3):

| No. | Temuan | Rencana |
| --- | --- | --- |
| 1 | Race condition: dua anggota bisa menyewa barang yang sama bersamaan | Reservasi atomik |
| 2 | ID memakai static ++ | AtomicInteger |
| 3 | setStatus bebas | Alur status terkontrol |
| 4 | Nama item dan resi unik hanya komentar | Tegakkan keunikan |
| 5 | Poin tidak pernah bertambah | Tambah poin saat barang kembali |
| 6 | Review dari pesanan batal lolos | Kecualikan status BATAL |
| 7 | Tanpa validasi input pengguna dan chat | Validasi di constructor |
| 8 | exec.mainClass salah, belum ada JUnit | Perbaiki pom.xml |

Hasil: Program sesi 2 berfungsi untuk satu alur sederhana; keandalannya belum teruji. Perbaikan dan pembuktiannya ada di Readme_S3.md.
