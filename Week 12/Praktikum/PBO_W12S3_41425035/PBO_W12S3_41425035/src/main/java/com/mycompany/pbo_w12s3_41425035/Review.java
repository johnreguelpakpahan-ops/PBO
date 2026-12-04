package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;
import java.util.Objects;

/** Ulasan atas satu barang. Hanya penyewa yang boleh membuatnya (diperiksa di constructor). */
public class Review {
    private final Anggota anggota;
    private final Barang barang;
    private final String deskripsi;
    private final LocalDate tanggal;

    public Review(Anggota anggota, Barang barang, String deskripsi, boolean pernahMenyewa)
            throws ReviewTidakValidException {
        this.anggota = Objects.requireNonNull(anggota);
        this.barang = Objects.requireNonNull(barang);
        if (!pernahMenyewa) throw new ReviewTidakValidException("Anggota belum pernah menyewa barang ini.");
        if (deskripsi == null || deskripsi.isBlank()) throw new IllegalArgumentException("Review wajib diisi.");
        this.deskripsi = deskripsi;
        this.tanggal = LocalDate.now();
    }
    public Anggota getAnggota() { return anggota; }
    public Barang getBarang() { return barang; }
    public String getDeskripsi() { return deskripsi; }
    public LocalDate getTanggal() { return tanggal; }
}
