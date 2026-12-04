package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;
import java.util.Objects;

public class DetailPemesanan {
    private final Barang barang;
    private final int lamaSewaPekan;
    private final LocalDate tanggalSewa, tanggalKembali;
    private final double hargaSewa;
    private StatusBarangPesanan status;

    public DetailPemesanan(Barang barang, int lamaSewaPekan, LocalDate tanggalSewa,
                           LevelKeanggotaan level) throws BarangTidakTersediaException {
        Objects.requireNonNull(barang, "Barang wajib diisi.");
        Objects.requireNonNull(tanggalSewa, "Tanggal sewa wajib diisi.");
        Objects.requireNonNull(level, "Level wajib diisi.");
        // Semua validasi & perhitungan dilakukan DULU (bisa melempar IAE/ISE) ...
        this.hargaSewa = barang.hitungHarga(level, lamaSewaPekan);
        this.barang = barang;
        this.lamaSewaPekan = lamaSewaPekan;
        this.tanggalSewa = tanggalSewa;
        this.tanggalKembali = tanggalSewa.plusWeeks(lamaSewaPekan);
        // ... baru terakhir barang dikunci secara atomik, sehingga kegagalan di atas tidak
        // meninggalkan barang yang "terkunci tapi tidak dipakai".
        barang.reservasi();
        this.status = StatusBarangPesanan.SEDANG_DIKONFIRMASI;
    }
    public Barang getBarang() { return barang; }
    public int getLamaSewaPekan() { return lamaSewaPekan; }
    public LocalDate getTanggalSewa() { return tanggalSewa; }
    public LocalDate getTanggalKembali() { return tanggalKembali; }
    public double getHargaSewa() { return hargaSewa; }
    public synchronized StatusBarangPesanan getStatus() { return status; }
    // Package-private: status hanya boleh diubah lewat Pemesanan agar konsisten dengan status pesanan.
    synchronized void setStatus(StatusBarangPesanan status) { this.status = Objects.requireNonNull(status); }
}
