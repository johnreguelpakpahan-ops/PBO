package com.mycompany.pbo_w12s3_41425035;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/** Menguji skenario multithreading: tidak boleh ada double-booking, ID ganda, atau data hilang. */
@Timeout(30) // jika terjadi deadlock, test gagal alih-alih menggantung selamanya
class ConcurrencyTest {

    /** Menjalankan 'tugas' pada n thread yang dimulai SERENTAK, lalu menunggu semuanya selesai. */
    private static void jalankanSerentak(int n, java.util.function.IntConsumer tugas) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(n);
        CountDownLatch siap = new CountDownLatch(n), mulai = new CountDownLatch(1);
        List<Future<?>> hasil = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            final int nomor = i;
            hasil.add(pool.submit(() -> {
                siap.countDown();
                try { mulai.await(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
                tugas.accept(nomor);
            }));
        }
        siap.await();
        mulai.countDown();
        try { for (Future<?> f : hasil) f.get(20, TimeUnit.SECONDS); } finally { pool.shutdownNow(); }
    }

    @RepeatedTest(20) // diulang karena race condition tidak selalu muncul pada percobaan pertama
    void barangSamaHanyaBisaDisewaSatuOrang() throws Exception {
        ToysRentService service = new ToysRentService();
        Barang rebutan = TestFixture.barang();
        AtomicInteger berhasil = new AtomicInteger(), ditolak = new AtomicInteger();
        jalankanSerentak(16, i -> {
            try {
                service.tambahBarang(service.buatPemesanan(TestFixture.anggota("A" + i)), rebutan, 1, LocalDate.now());
                berhasil.incrementAndGet();
            } catch (BarangTidakTersediaException e) {
                ditolak.incrementAndGet();
            } catch (StatusTidakValidException e) {
                fail(e);
            }
        });
        assertEquals(1, berhasil.get(), "tepat satu anggota yang boleh mendapatkan barang");
        assertEquals(15, ditolak.get());
        assertEquals(StatusBarang.DISEWA, rebutan.getStatus());
    }

    @Test void idBarangTidakPernahKembar() throws Exception {
        Set<Integer> idUnik = ConcurrentHashMap.newKeySet();
        AtomicInteger kembar = new AtomicInteger();
        jalankanSerentak(8, i -> {
            for (int k = 0; k < 200; k++) if (!idUnik.add(TestFixture.barang().getId())) kembar.incrementAndGet();
        });
        assertEquals(0, kembar.get());
        assertEquals(1600, idUnik.size());
    }

    @Test void idPemesananTidakPernahKembar() throws Exception {
        ToysRentService service = new ToysRentService();
        Anggota a = TestFixture.anggota("Andi");
        Set<String> idUnik = ConcurrentHashMap.newKeySet();
        jalankanSerentak(8, i -> { for (int k = 0; k < 100; k++) idUnik.add(service.buatPemesanan(a).getId()); });
        assertEquals(800, idUnik.size());
        assertEquals(800, service.getPemesanan().size());
    }

    @Test void chatDariBanyakThreadTidakHilang() throws Exception {
        ToysRentService service = new ToysRentService();
        Anggota a = TestFixture.anggota("Andi");
        jalankanSerentak(10, i -> { for (int k = 0; k < 100; k++) service.kirimChat(a, "pesan " + i + "-" + k); });
        assertEquals(1000, service.getChat().size());
    }

    @Test void poinDariBanyakThreadTidakHilang() throws Exception {
        Anggota a = TestFixture.anggota("Andi");
        jalankanSerentak(10, i -> { for (int k = 0; k < 1000; k++) a.tambahPoin(1); });
        assertEquals(10000, a.getPoin());
    }

    @Test void nomorResiYangSamaHanyaDiterimaSekali() throws Exception {
        ToysRentService service = new ToysRentService();
        Pemesanan p = service.buatPemesanan(TestFixture.anggota("Andi"));
        service.tambahBarang(p, TestFixture.barang(), 1, LocalDate.now());
        TestFixture.admin().konfirmasi(p);
        p.ubahStatus(StatusPemesanan.SEDANG_DISIAPKAN);
        AtomicInteger berhasil = new AtomicInteger();
        jalankanSerentak(12, i -> {
            try { service.tambahPengiriman(p, "RESI-SAMA", "Gudang", LocalDate.now(), 1000); berhasil.incrementAndGet(); }
            catch (DataDuplikatException | StatusTidakValidException e) { /* diharapkan untuk 11 thread lain */ }
        });
        assertEquals(1, berhasil.get());
        assertEquals(1000, p.getOngkosTotal(), "ongkos hanya dihitung dari pengiriman yang diterima");
    }

    @Test void namaItemSamaHanyaTerdaftarSekali() throws Exception {
        ToysRentService service = new ToysRentService();
        AtomicInteger berhasil = new AtomicInteger();
        jalankanSerentak(12, i -> {
            try { service.daftarkanItem(new Item("Item Rebutan", "B", 0, 1, "d", new Kategori("K", 1))); berhasil.incrementAndGet(); }
            catch (DataDuplikatException e) { /* diharapkan */ }
        });
        assertEquals(1, berhasil.get());
    }
}
