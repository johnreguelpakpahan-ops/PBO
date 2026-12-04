package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;
import java.util.Objects;

/** Pengembalian milik tepat satu pemesanan; bisa lebih dari satu karena tanggal kembali tiap barang berbeda. */
public class Pengembalian extends TransaksiLogistik {
    private final Pemesanan pemesanan;
    public Pengembalian(String resi, String metode, LocalDate tanggal, double ongkos, Pemesanan pemesanan) {
        super(resi, metode, tanggal, ongkos);
        this.pemesanan = Objects.requireNonNull(pemesanan, "Pemesanan wajib diisi.");
        pemesanan.tambahOngkos(ongkos); // ongkos masuk ke total ongkos pemesanan
    }
    @Override public String getJenisTransaksi() { return "Pengembalian"; }
    public Pemesanan getPemesanan() { return pemesanan; }
}
