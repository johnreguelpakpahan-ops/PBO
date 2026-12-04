package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Pusat logika bisnis ToysRent. Dirancang thread-safe: semua koleksi memakai
 * struktur data konkuren, sehingga aman dipakai banyak thread (anggota) sekaligus.
 */
public class ToysRentService {
    // [AUDIT] Draf AI memakai ArrayList biasa -> hilang/rusak jika ditulis banyak thread. Diganti CopyOnWriteArrayList.
    private final List<Pemesanan> pemesanan = new CopyOnWriteArrayList<>();
    private final List<TransaksiLogistik> logistik = new CopyOnWriteArrayList<>();
    private final List<Chat> chat = new CopyOnWriteArrayList<>();
    private final List<Review> review = new CopyOnWriteArrayList<>();
    // [AUDIT] "Nama item unik" & "nomor resi unik" hanya komentar di draf AI; sekarang benar-benar ditegakkan.
    private final Map<String, Item> katalog = new ConcurrentHashMap<>();
    private final Set<String> daftarResi = ConcurrentHashMap.newKeySet();

    /** Mendaftarkan item ke katalog; nama item harus unik (tidak peka huruf besar/kecil). */
    public void daftarkanItem(Item item) throws DataDuplikatException {
        Objects.requireNonNull(item, "Item wajib diisi.");
        String kunci = item.getNama().trim().toLowerCase();
        if (katalog.putIfAbsent(kunci, item) != null) // putIfAbsent bersifat atomik
            throw new DataDuplikatException("Nama item sudah terdaftar: " + item.getNama());
    }
    public Collection<Item> getKatalog() { return Collections.unmodifiableCollection(katalog.values()); }

    public Pemesanan buatPemesanan(Anggota anggota) {
        Pemesanan p = new Pemesanan(anggota);
        pemesanan.add(p);
        return p;
    }

    public void tambahBarang(Pemesanan p, Barang barang, int pekan, LocalDate tanggalSewa)
            throws BarangTidakTersediaException, StatusTidakValidException {
        // Constructor Detail mengunci barang secara atomik; jika gagal, exception naik ke pemanggil.
        DetailPemesanan d = new DetailPemesanan(barang, pekan, tanggalSewa, p.getAnggota().getLevel());
        p.tambahDetail(d);
    }

    public void tambahPengiriman(Pemesanan p, String resi, String metode, LocalDate tanggal, double ongkos)
            throws DataDuplikatException, StatusTidakValidException {
        StatusPemesanan s = p.getStatus();
        if (s != StatusPemesanan.SEDANG_DISIAPKAN && s != StatusPemesanan.SEDANG_DIKIRIM)
            throw new StatusTidakValidException("Pengiriman tidak dapat dibuat saat status pesanan " + s + ".");
        catatLogistik(resi, () -> new Pengiriman(resi, metode, tanggal, ongkos, p));
    }

    public void tambahPengembalian(Pemesanan p, String resi, String metode, LocalDate tanggal, double ongkos)
            throws DataDuplikatException, StatusTidakValidException {
        if (p.getStatus() != StatusPemesanan.DALAM_MASA_SEWA)
            throw new StatusTidakValidException("Pengembalian hanya untuk pesanan DALAM_MASA_SEWA (sekarang: " + p.getStatus() + ").");
        catatLogistik(resi, () -> new Pengembalian(resi, metode, tanggal, ongkos, p));
    }

    /** Menjaga keunikan nomor resi secara atomik, lalu membuat & mencatat transaksi logistik. */
    private void catatLogistik(String resi, java.util.function.Supplier<TransaksiLogistik> pembuat)
            throws DataDuplikatException {
        if (resi == null || resi.isBlank()) throw new IllegalArgumentException("Nomor resi wajib diisi.");
        if (!daftarResi.add(resi)) throw new DataDuplikatException("Nomor resi sudah dipakai: " + resi);
        try {
            logistik.add(pembuat.get());
        } catch (RuntimeException e) {
            daftarResi.remove(resi); // gagal membuat -> resi dilepas agar bisa dipakai lagi
            throw e;
        }
    }

    public void kirimChat(Pengguna pengirim, String pesan) { chat.add(new Chat(pengirim, pesan)); }

    public void tambahReview(Anggota anggota, Barang barang, String isi) throws ReviewTidakValidException {
        // [AUDIT] Draf AI menganggap barang pesanan yang BATAL sebagai "pernah menyewa". Sekarang dikecualikan.
        boolean pernahMenyewa = pemesanan.stream()
            .filter(p -> p.getAnggota().equals(anggota))
            .flatMap(p -> p.getDetail().stream())
            .anyMatch(d -> d.getBarang().equals(barang) && d.getStatus() != StatusBarangPesanan.BATAL);
        review.add(new Review(anggota, barang, isi, pernahMenyewa));
    }

    public void selesaikanPengembalian(Pemesanan p, DetailPemesanan detail) throws StatusTidakValidException {
        p.selesaikanDetail(detail);
    }

    public List<Pemesanan> getPemesanan() { return Collections.unmodifiableList(pemesanan); }
    public List<TransaksiLogistik> getLogistik() { return Collections.unmodifiableList(logistik); }
    public List<Chat> getChat() { return Collections.unmodifiableList(chat); }
    public List<Review> getReview() { return Collections.unmodifiableList(review); }
}
