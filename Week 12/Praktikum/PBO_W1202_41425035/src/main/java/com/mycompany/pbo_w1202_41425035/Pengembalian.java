/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;
import java.time.LocalDate;


public class Pengembalian extends TransaksiLogistik {
    private final Pemesanan pemesanan;
    public Pengembalian(String resi, String metode, LocalDate tanggal, double ongkos, Pemesanan pemesanan) {
        super(resi, metode, tanggal, ongkos); this.pemesanan = pemesanan;
        pemesanan.tambahOngkos(ongkos);
    }
    @Override public String getJenisTransaksi() { return "Pengembalian"; }
    public Pemesanan getPemesanan() { return pemesanan; }
}
