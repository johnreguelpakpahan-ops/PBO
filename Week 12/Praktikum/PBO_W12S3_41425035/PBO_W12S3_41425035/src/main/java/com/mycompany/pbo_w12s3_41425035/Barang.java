package com.mycompany.pbo_w12s3_41425035;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Barang {
    // [AUDIT] Draf AI memakai "static int ... ++" -> dua thread bisa mendapat Id yang sama. Diganti AtomicInteger.
    private static final AtomicInteger nomorBerikutnya = new AtomicInteger(1);
    private final int id;
    private final Item item;
    private final String warna, urlFoto;
    private final int lamaPenggunaanBulan;
    private String kondisi;
    private StatusBarang status;
    private final Map<LevelKeanggotaan, TarifBarang> tarif = new ConcurrentHashMap<>();

    public Barang(Item item, String warna, int lamaPenggunaanBulan, String kondisi, String urlFoto) {
        if (lamaPenggunaanBulan < 0) throw new IllegalArgumentException("Lama penggunaan tidak boleh negatif.");
        this.id = nomorBerikutnya.getAndIncrement();
        this.item = Objects.requireNonNull(item);
        this.warna = warna; this.lamaPenggunaanBulan = lamaPenggunaanBulan;
        this.kondisi = kondisi; this.urlFoto = urlFoto;
        this.status = StatusBarang.TERSEDIA;
    }
    public int getId() { return id; }
    public Item getItem() { return item; }
    public synchronized StatusBarang getStatus() { return status; }
    public synchronized void setStatus(StatusBarang status) { this.status = Objects.requireNonNull(status); }
    public void setKondisi(String kondisi) { this.kondisi = kondisi; }

    /**
     * [AUDIT - BUG KRITIS] Draf AI memeriksa "status == TERSEDIA" di DetailPemesanan lalu mengubahnya
     * ke DISEWA di Pemesanan (check-then-act terpisah). Dua anggota yang memesan bersamaan sama-sama
     * lolos pemeriksaan -> barang yang sama tersewa dua kali. Sekarang pemeriksaan + perubahan
     * dilakukan dalam SATU blok synchronized sehingga atomik.
     */
    public synchronized void reservasi() throws BarangTidakTersediaException {
        if (status != StatusBarang.TERSEDIA)
            throw new BarangTidakTersediaException("Barang #" + id + " tidak tersedia (status: " + status + ").");
        status = StatusBarang.DISEWA;
    }

    /** Melepas reservasi (pembatalan/pengembalian). Hanya barang berstatus DISEWA yang dikembalikan. */
    public synchronized void lepas() {
        if (status == StatusBarang.DISEWA) status = StatusBarang.TERSEDIA;
    }

    public void aturTarif(LevelKeanggotaan level, double royaltiPersen, double hargaPerPekan) {
        Objects.requireNonNull(level, "Level wajib diisi.");
        if (royaltiPersen < 0 || royaltiPersen > 100 || hargaPerPekan < 0
                || Double.isNaN(royaltiPersen) || Double.isNaN(hargaPerPekan))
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
    @Override public String toString() { return "Barang #" + id + " - " + item.getNama() + " [" + getStatus() + "]"; }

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
