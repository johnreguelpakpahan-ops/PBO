/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;
import java.time.LocalDate;


public class Review {
    private final Anggota anggota;
    private final Barang barang;
    private final String deskripsi;
    private final LocalDate tanggal;

    public Review(Anggota anggota, Barang barang, String deskripsi, boolean pernahMenyewa) {
        if (!pernahMenyewa) throw new IllegalArgumentException("Anggota belum pernah menyewa barang ini.");
        if (deskripsi == null || deskripsi.isBlank()) throw new IllegalArgumentException("Review wajib diisi.");
        this.anggota = anggota; this.barang = barang; this.deskripsi = deskripsi;
        this.tanggal = LocalDate.now();
    }
    public String getDeskripsi() { return deskripsi; }
    public LocalDate getTanggal() { return tanggal; }
}
