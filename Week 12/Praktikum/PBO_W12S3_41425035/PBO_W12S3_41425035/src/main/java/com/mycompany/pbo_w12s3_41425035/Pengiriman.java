package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;
import java.util.Objects;

/** Pengiriman milik tepat satu pemesanan; satu pemesanan boleh punya banyak pengiriman (bertahap). */
public class Pengiriman extends TransaksiLogistik {
    private final Pemesanan pemesanan;
    public Pengiriman(String resi, String metode, LocalDate tanggal, double ongkos, Pemesanan pemesanan) {
        super(resi, metode, tanggal, ongkos);
        this.pemesanan = Objects.requireNonNull(pemesanan, "Pemesanan wajib diisi.");
        pemesanan.tambahOngkos(ongkos); // ongkos masuk ke total ongkos pemesanan
    }
    @Override public String getJenisTransaksi() { return "Pengiriman"; }
    public Pemesanan getPemesanan() { return pemesanan; }
}
