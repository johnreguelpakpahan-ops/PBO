package com.mycompany.pbo_w12s3_41425035;

public enum LevelKeanggotaan {
    BRONZE("Bronze", 0, "Level awal"),
    SILVER("Silver", 100, "Anggota aktif"),
    GOLD("Gold", 300, "Anggota prioritas");

    private final String nama;
    // volatile: nilai ini bisa diubah manajemen (dari thread lain) dan harus langsung terlihat oleh semua thread.
    private volatile int minimumPoin;
    private final String deskripsi;

    LevelKeanggotaan(String nama, int minimumPoin, String deskripsi) {
        this.nama = nama; this.minimumPoin = minimumPoin; this.deskripsi = deskripsi;
    }
    public String getNama() { return nama; }
    public int getMinimumPoin() { return minimumPoin; }
    public String getDeskripsi() { return deskripsi; }
    public void setMinimumPoin(int nilai) {
        if (nilai < 0) throw new IllegalArgumentException("Minimum poin tidak boleh negatif.");
        minimumPoin = nilai;
    }
}
