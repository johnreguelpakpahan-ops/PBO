/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;


public class Item {
    private final String nama; // Nama item unik di dalam sistem.
    private final String bahan;
    private final int usiaMinimum, usiaMaksimum;
    private final String deskripsi;
    private final Kategori kategori;

    public Item(String nama, String bahan, int usiaMinimum, int usiaMaksimum,
                String deskripsi, Kategori kategori) {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama item wajib diisi.");
        if (usiaMinimum < 0 || usiaMaksimum < usiaMinimum) throw new IllegalArgumentException("Rentang usia tidak valid.");
        this.nama = nama; this.bahan = bahan; this.usiaMinimum = usiaMinimum;
        this.usiaMaksimum = usiaMaksimum; this.deskripsi = deskripsi; this.kategori = kategori;
    }
    public String getNama() { return nama; }
    public Kategori getKategori() { return kategori; }
    @Override public String toString() { return nama + " (" + kategori.getNama() + ")"; }
}
