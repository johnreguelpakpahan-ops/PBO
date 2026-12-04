package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Satu pemesanan dapat memuat beberapa detail barang. */
public class Pemesanan {
    public static final int POIN_PER_PEKAN = 10; // poin yang didapat anggota per pekan sewa yang selesai
    private static final AtomicInteger nomor = new AtomicInteger(1); // [AUDIT] thread-safe
    private final String id;
    private final Anggota anggota;
    private final LocalDateTime waktuPemesanan;
    private final List<DetailPemesanan> detail = new ArrayList<>();
    private StatusPemesanan status = StatusPemesanan.SEDANG_DIKONFIRMASI;
    private double ongkosTotal;

    public Pemesanan(Anggota anggota) {
        this.id = String.format("TR-%04d", nomor.getAndIncrement());
        this.anggota = Objects.requireNonNull(anggota);
        this.waktuPemesanan = LocalDateTime.now();
    }

    public synchronized void tambahDetail(DetailPemesanan d) throws StatusTidakValidException {
        if (status != StatusPemesanan.SEDANG_DIKONFIRMASI) {
            d.getBarang().lepas(); // lepas kunci barang yang sudah terlanjur direservasi oleh detail ini
            throw new StatusTidakValidException("Barang hanya bisa ditambah saat pesanan berstatus SEDANG_DIKONFIRMASI (sekarang: " + status + ").");
        }
        detail.add(d); // barang sudah dikunci atomik di constructor DetailPemesanan
    }

    /** Memindahkan status pesanan; melempar exception jika melanggar alur status. */
    public synchronized void ubahStatus(StatusPemesanan tujuan) throws StatusTidakValidException {
        Objects.requireNonNull(tujuan);
        if (!status.bolehKe(tujuan))
            throw new StatusTidakValidException("Status tidak boleh berpindah dari " + status + " ke " + tujuan + ".");
        if (tujuan == StatusPemesanan.MENUNGGU_PEMBAYARAN && detail.isEmpty())
            throw new StatusTidakValidException("Pesanan kosong tidak dapat dikonfirmasi.");
        if (tujuan == StatusPemesanan.SUDAH_DIKEMBALIKAN && !semuaDetailSelesai())
            throw new StatusTidakValidException("Masih ada barang yang belum dikembalikan.");

        status = tujuan;
        // Sinkronkan status tiap barang pesanan dengan status pesanan.
        StatusBarangPesanan statusDetail = switch (tujuan) {
            case SEDANG_DISIAPKAN -> StatusBarangPesanan.SEDANG_DISIAPKAN;
            case SEDANG_DIKIRIM -> StatusBarangPesanan.SEDANG_DIKIRIM;
            case DALAM_MASA_SEWA -> StatusBarangPesanan.DALAM_MASA_SEWA;
            case BATAL -> StatusBarangPesanan.BATAL;
            default -> null; // status lain tidak mengubah status barang
        };
        if (statusDetail != null) {
            for (DetailPemesanan d : detail) {
                if (d.getStatus() == StatusBarangPesanan.BATAL || d.getStatus() == StatusBarangPesanan.SUDAH_DIKEMBALIKAN) continue;
                d.setStatus(statusDetail);
                if (tujuan == StatusPemesanan.BATAL) d.getBarang().lepas(); // barang bisa dipesan orang lain lagi
            }
        }
    }

    public void batalkan() throws StatusTidakValidException { ubahStatus(StatusPemesanan.BATAL); }

    /**
     * Menyelesaikan pengembalian satu barang. Barang tersedia kembali, anggota mendapat poin,
     * dan bila semua barang sudah kembali status pesanan menjadi SUDAH_DIKEMBALIKAN.
     */
    public synchronized void selesaikanDetail(DetailPemesanan d) throws StatusTidakValidException {
        if (!detail.contains(d)) throw new IllegalArgumentException("Detail bukan bagian dari pemesanan ini.");
        if (d.getStatus() != StatusBarangPesanan.DALAM_MASA_SEWA)
            throw new StatusTidakValidException("Barang belum/tidak dalam masa sewa (status: " + d.getStatus() + ").");
        d.setStatus(StatusBarangPesanan.SUDAH_DIKEMBALIKAN);
        d.getBarang().lepas();
        anggota.tambahPoin(d.getLamaSewaPekan() * POIN_PER_PEKAN);
        if (semuaDetailSelesai()) ubahStatus(StatusPemesanan.SUDAH_DIKEMBALIKAN);
    }

    private boolean semuaDetailSelesai() {
        return detail.stream().allMatch(d ->
            d.getStatus() == StatusBarangPesanan.SUDAH_DIKEMBALIKAN || d.getStatus() == StatusBarangPesanan.BATAL);
    }

    public String getId() { return id; }
    public Anggota getAnggota() { return anggota; }
    public LocalDateTime getWaktuPemesanan() { return waktuPemesanan; }
    public synchronized List<DetailPemesanan> getDetail() { return List.copyOf(detail); }
    public synchronized StatusPemesanan getStatus() { return status; }
    public synchronized double getTotalHargaSewa() { return detail.stream().mapToDouble(DetailPemesanan::getHargaSewa).sum(); }
    public synchronized double getOngkosTotal() { return ongkosTotal; }
    public synchronized void tambahOngkos(double ongkos) {
        if (ongkos < 0 || Double.isNaN(ongkos)) throw new IllegalArgumentException("Ongkos tidak boleh negatif.");
        ongkosTotal += ongkos;
    }
}
