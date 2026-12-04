/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {
        // 1. Membuat kategori dan subkategori.
        Kategori motorik = new Kategori("Motorik Kasar", 1);
        Kategori rumahMainan = new Kategori("Rumah-Rumahan", 2);
        motorik.tambahSubKategori(rumahMainan);

        // 2. Membuat item dan barang fisik.
        Item item = new Item("Rumah Lego", "Plastik", 3, 8,
                "Rumah mainan bongkar pasang", rumahMainan);
        Barang barang = new Barang(item, "Merah", 2, "Baik", "https://contoh.com/foto.jpg");

        // 3. Mengatur tarif sesuai contoh pada soal praktikum.
        barang.aturTarif(LevelKeanggotaan.BRONZE, 5, 20000);
        barang.aturTarif(LevelKeanggotaan.SILVER, 10, 15000);
        barang.aturTarif(LevelKeanggotaan.GOLD, 15, 10000);

        // 4. Membuat anggota dan admin.
        Anggota anggota = new Anggota("Andi", "andi@email.com",
                LocalDate.of(2004, 5, 10), "123456789", "08123456789");
        anggota.tambahAlamat(new Alamat("Rumah", "Jalan Del", "10", "Laguboti", "22381"));
        Admin admin = new Admin("Budi", "admin@toysrent.com",
                LocalDate.of(1990, 1, 1), "987654321", "08111111111");

        // 5. Polymorphism: referensi bertipe Pengguna menunjuk objek berbeda.
        Pengguna pengguna1 = anggota;
        Pengguna pengguna2 = admin;
        System.out.println("=== TOYSRENT ===");
        System.out.println(pengguna1.getNamaLengkap() + " - " + pengguna1.getPeran());
        System.out.println(pengguna2.getNamaLengkap() + " - " + pengguna2.getPeran());

        // 6. Membuat pemesanan dan menambahkan barang.
        ToysRentService service = new ToysRentService();
        Pemesanan pesanan = service.buatPemesanan(anggota);
        service.tambahBarang(pesanan, barang, 2, LocalDate.now().plusDays(1));

        // 7. Admin mengonfirmasi pesanan.
        admin.konfirmasi(pesanan);

        // 8. Mencatat pengiriman dan chat.
        service.tambahPengiriman(pesanan, "TRK-001", "Dikirim ke alamat",
                LocalDate.now().plusDays(1), 10000);
        service.kirimChat(admin, "Pesanan Anda sedang diproses.");

        // 9. Menampilkan ringkasan simulasi.
        System.out.println("ID Pesanan       : " + pesanan.getId());
        System.out.println("Level Anggota    : " + anggota.getLevel().getNama());
        System.out.println("Barang           : " + barang);
        System.out.println("Total Harga Sewa : Rp" + pesanan.getTotalHargaSewa());
        System.out.println("Ongkos           : Rp" + pesanan.getOngkosTotal());
        System.out.println("Status Pesanan   : " + pesanan.getStatus());
        System.out.println("Alamat           : " + anggota.getAlamat("Rumah"));
        System.out.println("Pesan Admin      : " + service.getChat().get(0).getKonten());

        // 10. Mengembalikan barang sebagai simulasi akhir.
        service.selesaikanPengembalian(pesanan.getDetail().get(0));
        System.out.println("Status Barang setelah kembali: " + barang.getStatus());
    }
}
