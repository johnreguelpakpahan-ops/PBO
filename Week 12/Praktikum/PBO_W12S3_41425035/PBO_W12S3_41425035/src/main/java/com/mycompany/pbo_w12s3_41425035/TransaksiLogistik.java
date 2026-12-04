package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;
import java.util.Objects;

/** Abstract class: kesamaan Pengiriman & Pengembalian (resi, metode, tanggal, ongkos). */
public abstract class TransaksiLogistik {
    protected final String nomorResi;
    protected final String metode;
    protected final LocalDate tanggal;
    protected final double ongkos;

    protected TransaksiLogistik(String nomorResi, String metode, LocalDate tanggal, double ongkos) {
        if (nomorResi == null || nomorResi.isBlank()) throw new IllegalArgumentException("Nomor resi wajib diisi.");
        if (ongkos < 0 || Double.isNaN(ongkos)) throw new IllegalArgumentException("Ongkos tidak boleh negatif.");
        this.nomorResi = nomorResi;
        this.metode = Objects.requireNonNull(metode, "Metode wajib diisi.");
        this.tanggal = Objects.requireNonNull(tanggal, "Tanggal wajib diisi.");
        this.ongkos = ongkos;
    }
    public String getNomorResi() { return nomorResi; }
    public String getMetode() { return metode; }
    public LocalDate getTanggal() { return tanggal; }
    public double getOngkos() { return ongkos; }
    public abstract String getJenisTransaksi();
}
