/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;


public enum LevelKeanggotaan {
    BRONZE("Bronze", 0, "Level awal"),
    SILVER("Silver", 100, "Anggota aktif"),
    GOLD("Gold", 300, "Anggota prioritas");

    private final String nama;
    private int minimumPoin;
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
