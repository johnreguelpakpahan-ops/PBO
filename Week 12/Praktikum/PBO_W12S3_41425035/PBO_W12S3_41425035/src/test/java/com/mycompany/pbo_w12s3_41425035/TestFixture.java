package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;

/** Pembantu pembuat objek uji agar setiap test ringkas dan tidak saling bergantung. */
final class TestFixture {
    private TestFixture() {}
    private static int urut = 0;

    static Item item() {
        return new Item("Item Uji " + (++urut), "Plastik", 1, 5, "deskripsi", new Kategori("Kategori Uji", 1));
    }
    /** Barang dengan tarif contoh soal: Bronze 20.000, Silver 15.000, Gold 10.000 per pekan. */
    static Barang barang() {
        Barang b = new Barang(item(), "Merah", 1, "Baik", "https://contoh.com/f.jpg");
        b.aturTarif(LevelKeanggotaan.BRONZE, 5, 20000);
        b.aturTarif(LevelKeanggotaan.SILVER, 10, 15000);
        b.aturTarif(LevelKeanggotaan.GOLD, 15, 10000);
        return b;
    }
    static Anggota anggota(String nama) {
        return new Anggota(nama, nama.toLowerCase() + "@email.com", LocalDate.of(2000, 1, 1), "123", "0812");
    }
    static Admin admin() {
        return new Admin("Admin", "admin@toysrent.com", LocalDate.of(1990, 1, 1), "999", "0811");
    }
}
