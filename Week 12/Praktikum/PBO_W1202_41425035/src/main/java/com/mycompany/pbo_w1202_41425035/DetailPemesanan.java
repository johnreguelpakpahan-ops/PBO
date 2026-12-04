/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.time.LocalDate;


public class DetailPemesanan {
    private final Barang barang;
    private final int lamaSewaPekan;
    private final LocalDate tanggalSewa, tanggalKembali;
    private final double hargaSewa;
    private StatusBarangPesanan status;

    public DetailPemesanan(Barang barang, int lamaSewaPekan, LocalDate tanggalSewa,
                           LevelKeanggotaan level) {
        if (barang.getStatus() != StatusBarang.TERSEDIA)
            throw new IllegalStateException("Barang tidak tersedia: " + barang);
        this.barang = barang;
        this.lamaSewaPekan = lamaSewaPekan;
        this.tanggalSewa = tanggalSewa;
        this.tanggalKembali = tanggalSewa.plusWeeks(lamaSewaPekan);
        this.hargaSewa = barang.hitungHarga(level, lamaSewaPekan);
        this.status = StatusBarangPesanan.SEDANG_DIKONFIRMASI;
    }
    public Barang getBarang() { return barang; }
    public LocalDate getTanggalSewa() { return tanggalSewa; }
    public LocalDate getTanggalKembali() { return tanggalKembali; }
    public double getHargaSewa() { return hargaSewa; }
    public StatusBarangPesanan getStatus() { return status; }
    public void setStatus(StatusBarangPesanan status) { this.status = status; }
}
