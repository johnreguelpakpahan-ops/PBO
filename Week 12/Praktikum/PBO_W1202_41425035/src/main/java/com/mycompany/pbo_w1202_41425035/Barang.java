/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.util.*;


public class Barang {
    private static int nomorBerikutnya = 1;
    private final int id;
    private final Item item;
    private final String warna, urlFoto;
    private final int lamaPenggunaanBulan;
    private String kondisi;
    private StatusBarang status;
    private final Map<LevelKeanggotaan, TarifBarang> tarif = new EnumMap<>(LevelKeanggotaan.class);

    public Barang(Item item, String warna, int lamaPenggunaanBulan, String kondisi, String urlFoto) {
        this.id = nomorBerikutnya++;
        this.item = Objects.requireNonNull(item);
        this.warna = warna; this.lamaPenggunaanBulan = lamaPenggunaanBulan;
        this.kondisi = kondisi; this.urlFoto = urlFoto;
        this.status = StatusBarang.TERSEDIA;
    }
    public int getId() { return id; }
    public Item getItem() { return item; }
    public StatusBarang getStatus() { return status; }
    public void setStatus(StatusBarang status) { this.status = Objects.requireNonNull(status); }
    public void setKondisi(String kondisi) { this.kondisi = kondisi; }

    public void aturTarif(LevelKeanggotaan level, double royaltiPersen, double hargaPerPekan) {
        if (royaltiPersen < 0 || royaltiPersen > 100 || hargaPerPekan < 0)
            throw new IllegalArgumentException("Tarif tidak valid.");
        tarif.put(level, new TarifBarang(royaltiPersen, hargaPerPekan));
    }
    public TarifBarang getTarif(LevelKeanggotaan level) {
        TarifBarang hasil = tarif.get(level);
        if (hasil == null) throw new IllegalStateException("Tarif untuk level " + level.getNama() + " belum diatur.");
        return hasil;
    }
    public double hitungHarga(LevelKeanggotaan level, int jumlahPekan) {
        if (jumlahPekan <= 0) throw new IllegalArgumentException("Lama sewa harus lebih dari 0 pekan.");
        return getTarif(level).getHargaPerPekan() * jumlahPekan;
    }
    @Override public String toString() { return "Barang #" + id + " - " + item.getNama() + " [" + status + "]"; }

    /** Nilai tarif untuk satu barang dan satu level keanggotaan. */
    public static class TarifBarang {
        private final double royaltiPersen, hargaPerPekan;
        public TarifBarang(double royaltiPersen, double hargaPerPekan) {
            this.royaltiPersen = royaltiPersen; this.hargaPerPekan = hargaPerPekan;
        }
        public double getRoyaltiPersen() { return royaltiPersen; }
        public double getHargaPerPekan() { return hargaPerPekan; }
    }
}
