

## **1. Tulis Kebutuhan (Requirement)**

**Tujuan:** Menentukan kebutuhan program sebelum membuat dan memeriksa kode yang dihasilkan AI.

Pada tahap ini, saya membaca soal praktikum PBO W12S2 dan mengidentifikasi kebutuhan aplikasi ToysRent. Aplikasi ini digunakan untuk mengelola penyewaan mainan dan aksesoris anak-anak. Kebutuhan tersebut meliputi pengelolaan anggota, admin, kategori, item, barang, keanggotaan, pemesanan, pengiriman, pengembalian, chat, dan review.

Kebutuhan utama yang harus dipenuhi oleh program adalah:

1. Pengguna terdiri dari anggota dan admin.
2. Anggota memiliki level Bronze, Silver, dan Gold.
3. Setiap anggota mempunyai jumlah poin.
4. Setiap barang mempunyai harga sewa dan persentase royalti berdasarkan level keanggotaan.
5. Anggota dapat memesan beberapa barang sekaligus.
6. Pemesanan mempunyai status.
7. Pengiriman dan pengembalian dapat dilakukan secara bertahap.
8. Anggota dapat berkomunikasi dengan admin melalui chat.
9. Anggota yang pernah atau sedang menyewa dapat memberikan review.

**Hasil:** Diperoleh daftar kebutuhan yang menjadi pedoman dalam pembuatan program ToysRent.

## **2. Baca Draf (Code Review)**

**Tujuan:** Memeriksa kode yang dihasilkan AI agar sesuai dengan kebutuhan aplikasi.

Pada tahap ini, saya memeriksa setiap class Java yang telah dibuat di NetBeans. Pemeriksaan dilakukan dengan mencocokkan atribut, constructor, dan method pada setiap class dengan kebutuhan aplikasi ToysRent.

Beberapa bagian kode yang diperiksa:

| No. | Class        | Pemeriksaan                                         |
| --- | ------------ | --------------------------------------------------- |
| 1   | Pengguna     | Memiliki atribut umum pengguna dan abstract method. |
| 2   | Anggota      | Memiliki poin dan level keanggotaan.                |
| 3   | Admin        | Memiliki method konfirmasi pemesanan.               |
| 4   | Kategori     | Memiliki kategori dan subkategori.                  |
| 5   | Item         | Menyimpan informasi jenis mainan.                   |
| 6   | Barang       | Menyimpan kondisi dan tarif sewa.                   |
| 7   | Pemesanan    | Menyimpan detail dan status pesanan.                |
| 8   | Pengiriman   | Mencatat pengiriman barang.                         |
| 9   | Pengembalian | Mencatat pengembalian barang.                       |
| 10  | Review       | Mengatur pemberian ulasan barang.                   |

Selain itu, saya memeriksa penerapan konsep OOP, seperti inheritance, polymorphism, encapsulation, serta abstract class.

**Contoh kode yang diperiksa:**

```
public class Admin extends Pengguna {

    public Admin(String nama, String email, LocalDate lahir,
                 String ktp, String telepon) {
        super(nama, email, lahir, ktp, telepon);
    }

    @Override
    public String getPeran() {
        return "Admin";
    }
}
```

Kode tersebut menunjukkan bahwa class `Admin` mewarisi class `Pengguna` dan mengimplementasikan method `getPeran()`.

**Hasil:** Kode diperiksa untuk memastikan setiap class dan method sesuai dengan kebutuhan program.

## **3. Jalankan dan Debug (Run and Debug)**

**Tujuan:** Menjalankan program untuk mengetahui apakah kode dapat bekerja dengan benar.

Pada tahap ini, saya menjalankan aplikasi ToysRent melalui NetBeans menggunakan file `Main.java`. Program dijalankan untuk memeriksa apakah seluruh class dapat digunakan dan apakah simulasi aplikasi berjalan sesuai kebutuhan.

Langkah pengerjaan:

1. Membuka project ToysRent di NetBeans.
2. Memastikan seluruh file Java berada dalam package yang sama.
3. Membuka file `Main.java`.
4. Menjalankan program menggunakan Run Project.
5. Memeriksa hasil program pada jendela Output.
6. Jika ditemukan kesalahan, melakukan debugging untuk mengetahui penyebabnya.

**Contoh simulasi yang diperiksa:**

- Membuat objek anggota dan admin.
- Menampilkan level keanggotaan.
- Membuat pemesanan barang.
- Menghitung harga sewa.
- Mengonfirmasi pemesanan.
- Mencatat pengiriman.
- Melakukan pengembalian barang.

**Contoh hasil Output yang diharapkan:**

```
=== TOYSRENT ===
Andi - Anggota
Budi - Admin
ID Pesanan       : TR-0001
Level Anggota    : Bronze
Barang           : Barang #1 - Rumah Lego
Total Harga Sewa : Rp40000.0
Ongkos           : Rp10000.0
Status Pesanan   : MENUNGGU_PEMBAYARAN
```

*Catatan: Output tersebut merupakan contoh simulasi; hasil aktual mengikuti data yang digunakan saat menjalankan program.*

**Hasil:** Program dijalankan untuk memeriksa kesalahan dan memastikan fungsionalitas berjalan sesuai kebutuhan.

## **4. Tulis Test JUnit (Unit Testing)**

**Tujuan:** Menguji setiap method untuk memastikan hasilnya benar.

Pada tahap ini, saya membuat pengujian menggunakan JUnit untuk memeriksa fungsi-fungsi penting dalam aplikasi ToysRent. Pengujian dilakukan dengan memberikan input dan membandingkan hasil aktual dengan hasil yang diharapkan.

Beberapa pengujian yang dilakukan:

| No. | Pengujian                    | Hasil yang diharapkan                |
| --- | ---------------------------- | ------------------------------------ |
| 1   | Menghitung harga sewa Bronze | Rp20.000 per pekan.                  |
| 2   | Menghitung harga sewa Silver | Rp15.000 per pekan.                  |
| 3   | Menghitung harga sewa Gold   | Rp10.000 per pekan.                  |
| 4   | Menambahkan poin anggota     | Jumlah poin bertambah.               |
| 5   | Mengubah status barang       | Status barang berubah sesuai proses. |
| 6   | Membuat pemesanan            | Pemesanan berhasil dibuat.           |
| 7   | Memberikan review            | Review hanya diterima dari penyewa.  |

**Contoh kode pengujian JUnit:**

```
@Test
void hargaSewaBronzeDuaPekan() {
    assertEquals(
        40000,
        buatBarang().hitungHarga(
            LevelKeanggotaan.BRONZE, 2
        )
    );
}
```

Kode tersebut menguji harga sewa barang untuk anggota Bronze selama dua pekan.

**Hasil:** Pengujian digunakan untuk mengetahui apakah setiap method menghasilkan nilai sesuai dengan yang diharapkan.

## **5. Perbaiki dan Uji Ulang (Fix and Retest)**

**Tujuan:** Memperbaiki kesalahan yang ditemukan dan menjalankan pengujian kembali.

Pada tahap ini, saya memeriksa hasil pengujian sebelumnya. Apabila terdapat kesalahan pada program, saya memperbaiki bagian kode yang bermasalah kemudian menjalankan kembali program dan pengujian JUnit.

Langkah pengerjaan:

1. Memeriksa hasil pengujian JUnit.
2. Mengidentifikasi method yang mengalami kesalahan.
3. Memperbaiki kode yang tidak sesuai.
4. Menjalankan kembali program ToysRent.
5. Menjalankan kembali seluruh pengujian JUnit.
6. Memastikan hasil pengujian sesuai dengan kebutuhan.

**Contoh pemeriksaan hasil:**

| Pengujian           | Kondisi yang diharapkan |
| ------------------- | ----------------------- |
| Harga sewa Bronze   | Passed                  |
| Harga sewa Silver   | Passed                  |
| Harga sewa Gold     | Passed                  |
| Penambahan poin     | Passed                  |
| Validasi review     | Passed                  |
| Pengembalian barang | Passed                  |

