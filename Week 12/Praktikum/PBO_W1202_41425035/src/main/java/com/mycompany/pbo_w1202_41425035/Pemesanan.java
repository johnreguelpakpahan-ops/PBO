/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.time.LocalDateTime;
import java.util.*;

/** Satu pemesanan dapat memuat beberapa detail barang. */
public class Pemesanan {
    private static int nomor = 1;
    private final String id;
    private final Anggota anggota;
    private final LocalDateTime waktuPemesanan;
    private final List<DetailPemesanan> detail = new ArrayList<>();
    private StatusPemesanan status = StatusPemesanan.SEDANG_DIKONFIRMASI;
    private double ongkosTotal;

    public Pemesanan(Anggota anggota) {
        this.id = String.format("TR-%04d", nomor++);
        this.anggota = Objects.requireNonNull(anggota);
        this.waktuPemesanan = LocalDateTime.now();
    }
    public void tambahDetail(DetailPemesanan d) {
        detail.add(d);
        d.getBarang().setStatus(StatusBarang.DISEWA); // Mengunci barang agar tidak dipesan ganda.
    }
    public String getId() { return id; }
    public Anggota getAnggota() { return anggota; }
    public List<DetailPemesanan> getDetail() { return Collections.unmodifiableList(detail); }
    public StatusPemesanan getStatus() { return status; }
    public void setStatus(StatusPemesanan status) { this.status = status; }
    public double getTotalHargaSewa() { return detail.stream().mapToDouble(DetailPemesanan::getHargaSewa).sum(); }
    public double getOngkosTotal() { return ongkosTotal; }
    public void tambahOngkos(double ongkos) {
        if (ongkos < 0) throw new IllegalArgumentException("Ongkos tidak boleh negatif.");
        ongkosTotal += ongkos;
    }
}
