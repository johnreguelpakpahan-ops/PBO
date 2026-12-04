package com.mycompany.pbo_w12s3_41425035;


/** Jenis mainan/aksesoris (katalog). Satu Item bisa punya banyak Barang fisik. */
public class Item {
    private final String nama; // Nama item unik di dalam sistem.
    private final String bahan;
    private final int usiaMinimum, usiaMaksimum;
    private final String deskripsi;
    private final Kategori kategori;

    public Item(String nama, String bahan, int usiaMinimum, int usiaMaksimum,
                String deskripsi, Kategori kategori) {
        // Validasi di constructor: objek Item tidak pernah berada dalam keadaan tidak valid.
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama item wajib diisi.");
        if (usiaMinimum < 0 || usiaMaksimum < usiaMinimum) throw new IllegalArgumentException("Rentang usia tidak valid.");
        this.nama = nama; this.bahan = bahan; this.usiaMinimum = usiaMinimum;
        this.usiaMaksimum = usiaMaksimum; this.deskripsi = deskripsi; this.kategori = kategori;
    }
    // Hanya getter (tanpa setter): atribut bersifat final => immutable, aman dibagi antar thread.
    public String getNama() { return nama; }
    public Kategori getKategori() { return kategori; }
    @Override public String toString() { return nama + " (" + kategori.getNama() + ")"; }
}
