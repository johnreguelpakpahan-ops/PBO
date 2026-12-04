package com.mycompany.pbo_w12s3_41425035;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        try {
            simulasiUtama();
            simulasiException();
            simulasiMultithreading();
        } catch (ToysRentException | IOException e) {
            // Penanganan terakhir: pesan jelas ke pengguna, bukan stack trace mentah.
            System.out.println("Simulasi berhenti karena kesalahan: " + e.getMessage());
        }
    }

    /** Alur normal: dari katalog sampai pengembalian, ditambah I/O file. */
    private static void simulasiUtama() throws ToysRentException, IOException {
        System.out.println("=== TOYSRENT: ALUR UTAMA ===");
        // 1. Kategori, item, barang, tarif.
        Kategori motorik = new Kategori("Motorik Kasar", 1);
        Kategori rumahMainan = new Kategori("Rumah-Rumahan", 2);
        motorik.tambahSubKategori(rumahMainan);
        Item item = new Item("Rumah Lego", "Plastik", 3, 8, "Rumah mainan bongkar pasang", rumahMainan);
        ToysRentService service = new ToysRentService();
        service.daftarkanItem(item);
        Barang barang = new Barang(item, "Merah", 2, "Baik", "https://contoh.com/foto.jpg");
        barang.aturTarif(LevelKeanggotaan.BRONZE, 5, 20000);
        barang.aturTarif(LevelKeanggotaan.SILVER, 10, 15000);
        barang.aturTarif(LevelKeanggotaan.GOLD, 15, 10000);

        // 2. Pengguna; polymorphism: referensi Pengguna menunjuk objek Anggota & Admin.
        Anggota anggota = new Anggota("Andi", "andi@email.com", LocalDate.of(2004, 5, 10), "123456789", "08123456789");
        anggota.tambahAlamat(new Alamat("Rumah", "Jalan Del", "10", "Laguboti", "22381"));
        Admin admin = new Admin("Budi", "admin@toysrent.com", LocalDate.of(1990, 1, 1), "987654321", "08111111111");
        for (Pengguna p : List.of(anggota, admin)) System.out.println(p.getNamaLengkap() + " - " + p.getPeran());

        // 3. Pemesanan melewati seluruh alur status.
        Pemesanan pesanan = service.buatPemesanan(anggota);
        service.tambahBarang(pesanan, barang, 2, LocalDate.now().plusDays(1));
        admin.konfirmasi(pesanan);                                   // -> MENUNGGU_PEMBAYARAN
        pesanan.ubahStatus(StatusPemesanan.SEDANG_DISIAPKAN);        // pembayaran diterima
        service.tambahPengiriman(pesanan, "TRK-001", "Dikirim ke alamat", LocalDate.now().plusDays(1), 10000);
        pesanan.ubahStatus(StatusPemesanan.SEDANG_DIKIRIM);
        pesanan.ubahStatus(StatusPemesanan.DALAM_MASA_SEWA);

        // 4. Chat dan review (review sah karena anggota sedang menyewa).
        service.kirimChat(anggota, "Barang sudah saya terima, terima kasih.\nKondisinya bagus!");
        service.kirimChat(admin, "Pesanan Anda sedang diproses.");
        service.tambahReview(anggota, barang, "Mainan awet dan bersih.");

        // 5. Pengembalian.
        service.tambahPengembalian(pesanan, "RET-001", "Jemput di alamat", LocalDate.now().plusWeeks(2), 8000);
        service.selesaikanPengembalian(pesanan, pesanan.getDetail().get(0));

        System.out.println("ID Pesanan       : " + pesanan.getId());
        System.out.println("Total Harga Sewa : Rp" + pesanan.getTotalHargaSewa());
        System.out.println("Ongkos           : Rp" + pesanan.getOngkosTotal());
        System.out.println("Status Pesanan   : " + pesanan.getStatus());
        System.out.println("Barang           : " + barang);
        System.out.println("Poin / Level     : " + anggota.getPoin() + " / " + anggota.getLevel().getNama());

        // 6. I/O Stream: simpan ke folder output/ lalu baca kembali.
        Path folder = Files.createDirectories(Path.of("output"));
        PenyimpananData.simpanChat(service.getChat(), folder.resolve("chat.txt"));
        PenyimpananData.simpanLaporan(pesanan, folder.resolve("laporan_" + pesanan.getId() + ".txt"));
        PenyimpananData.simpanMasterLevel(folder.resolve("level.dat"));
        System.out.println("Chat terbaca dari file: " + PenyimpananData.muatChat(folder.resolve("chat.txt")).size() + " pesan");
    }

    /** Menunjukkan bahwa kesalahan ditangani dengan try-catch, bukan membuat program crash. */
    private static void simulasiException() {
        System.out.println("\n=== EXCEPTION HANDLING ===");
        ToysRentService service = new ToysRentService();
        Kategori k = new Kategori("Stroller", 1);
        Item item = new Item("Stroller Lipat", "Aluminium", 0, 3, "Stroller ringan", k);
        Barang barang = new Barang(item, "Biru", 1, "Baik", "https://contoh.com/s.jpg");
        barang.aturTarif(LevelKeanggotaan.BRONZE, 5, 25000);
        Anggota a = new Anggota("Sari", "sari@email.com", LocalDate.of(2003, 3, 3), "111", "0811");
        Anggota b = new Anggota("Tono", "tono@email.com", LocalDate.of(2002, 2, 2), "222", "0822");

        try { // 1. Item duplikat
            service.daftarkanItem(item);
            service.daftarkanItem(new Item("stroller lipat", "Besi", 0, 3, "Duplikat", k));
        } catch (DataDuplikatException e) { System.out.println("[Duplikat] " + e.getMessage()); }

        try { // 2. Barang sudah disewa orang lain
            service.tambahBarang(service.buatPemesanan(a), barang, 1, LocalDate.now());
            service.tambahBarang(service.buatPemesanan(b), barang, 1, LocalDate.now());
        } catch (ToysRentException e) { System.out.println("[Barang] " + e.getMessage()); }

        try { // 3. Loncat status
            service.getPemesanan().get(0).ubahStatus(StatusPemesanan.DALAM_MASA_SEWA);
        } catch (StatusTidakValidException e) { System.out.println("[Status] " + e.getMessage()); }

        try { // 4. Review oleh anggota yang belum menyewa
            service.tambahReview(b, barang, "Bagus sekali");
        } catch (ReviewTidakValidException e) { System.out.println("[Review] " + e.getMessage()); }

        try { // 5. Input tidak valid (unchecked exception)
            new Anggota("", "bukan-email", LocalDate.now(), "1", "1");
        } catch (IllegalArgumentException e) { System.out.println("[Input] " + e.getMessage()); }

        try { // 6. File tidak ada (checked IOException dari I/O)
            PenyimpananData.muatChat(Path.of("output", "tidak-ada.txt"));
        } catch (IOException e) { System.out.println("[I/O] File tidak bisa dibaca: " + e.getClass().getSimpleName()); }
        finally { System.out.println("[finally] blok pembersihan selalu dijalankan."); }
    }

    /** 8 anggota berebut 1 barang secara bersamaan; harus tepat 1 yang berhasil. */
    private static void simulasiMultithreading() {
        System.out.println("\n=== MULTITHREADING ===");
        ToysRentService service = new ToysRentService();
        Item item = new Item("Car Seat Premium", "Kain", 0, 4, "Car seat bayi", new Kategori("Car Seat", 1));
        Barang rebutan = new Barang(item, "Abu", 1, "Baik", "https://contoh.com/c.jpg");
        rebutan.aturTarif(LevelKeanggotaan.BRONZE, 5, 30000);

        int jumlahPenyewa = 8;
        ExecutorService pool = Executors.newFixedThreadPool(jumlahPenyewa);
        CountDownLatch mulai = new CountDownLatch(1); // semua thread menunggu aba-aba agar benar-benar serentak
        AtomicInteger berhasil = new AtomicInteger(), gagal = new AtomicInteger();
        List<Future<?>> tugas = new ArrayList<>();
        for (int i = 1; i <= jumlahPenyewa; i++) {
            final Anggota penyewa = new Anggota("Penyewa" + i, "p" + i + "@email.com", LocalDate.of(2000, 1, 1), "k" + i, "08" + i);
            tugas.add(pool.submit(() -> {
                try {
                    mulai.await();
                    service.tambahBarang(service.buatPemesanan(penyewa), rebutan, 1, LocalDate.now());
                    berhasil.incrementAndGet();
                } catch (BarangTidakTersediaException e) {
                    gagal.incrementAndGet();
                } catch (InterruptedException | StatusTidakValidException e) {
                    Thread.currentThread().interrupt();
                }
                return null;
            }));
        }
        mulai.countDown();
        try {
            for (Future<?> f : tugas) f.get(5, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            System.out.println("Thread bermasalah: " + e);
        } finally {
            pool.shutdown(); // wajib: melepas thread pool
        }
        System.out.println("Berhasil menyewa: " + berhasil.get() + ", ditolak: " + gagal.get() + " (seharusnya 1 dan " + (jumlahPenyewa - 1) + ")");
    }
}
