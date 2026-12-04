/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.time.LocalDate;
import java.util.*;


public class ToysRentService {
    private final List<Pemesanan> pemesanan = new ArrayList<>();
    private final List<TransaksiLogistik> logistik = new ArrayList<>();
    private final List<Chat> chat = new ArrayList<>();
    private final List<Review> review = new ArrayList<>();

    public Pemesanan buatPemesanan(Anggota anggota) {
        Pemesanan p = new Pemesanan(anggota);
        pemesanan.add(p);
        return p;
    }

    public void tambahBarang(Pemesanan p, Barang barang, int pekan, LocalDate tanggalSewa) {
        DetailPemesanan d = new DetailPemesanan(barang, pekan, tanggalSewa, p.getAnggota().getLevel());
        p.tambahDetail(d);
    }

    public void tambahPengiriman(Pemesanan p, String resi, String metode,
                                 LocalDate tanggal, double ongkos) {
        logistik.add(new Pengiriman(resi, metode, tanggal, ongkos, p));
    }

    public void tambahPengembalian(Pemesanan p, String resi, String metode,
                                   LocalDate tanggal, double ongkos) {
        logistik.add(new Pengembalian(resi, metode, tanggal, ongkos, p));
    }

    public void kirimChat(Pengguna pengirim, String pesan) { chat.add(new Chat(pengirim, pesan)); }

    public void tambahReview(Anggota anggota, Barang barang, String isi) {
        boolean pernahMenyewa = pemesanan.stream()
            .filter(p -> p.getAnggota().equals(anggota))
            .flatMap(p -> p.getDetail().stream())
            .anyMatch(d -> d.getBarang().equals(barang));
        review.add(new Review(anggota, barang, isi, pernahMenyewa));
    }

    public void selesaikanPengembalian(DetailPemesanan detail) {
        detail.setStatus(StatusBarangPesanan.SUDAH_DIKEMBALIKAN);
        detail.getBarang().setStatus(StatusBarang.TERSEDIA);
    }

    public List<Pemesanan> getPemesanan() { return Collections.unmodifiableList(pemesanan); }
    public List<TransaksiLogistik> getLogistik() { return Collections.unmodifiableList(logistik); }
    public List<Chat> getChat() { return Collections.unmodifiableList(chat); }
    public List<Review> getReview() { return Collections.unmodifiableList(review); }
}
