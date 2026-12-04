package com.mycompany.pbo_w12s3_41425035;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PemesananTest {
    private ToysRentService service;
    private Anggota andi;
    private Admin admin;

    @BeforeEach void siapkan() {
        service = new ToysRentService();
        andi = TestFixture.anggota("Andi");
        admin = TestFixture.admin();
    }

    @Test void totalHargaAdalahJumlahSemuaBarangDenganLamaSewaBerbeda() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 2, LocalDate.now()); // 2 x 20.000
        service.tambahBarang(p, TestFixture.barang(), 4, LocalDate.now()); // 4 x 20.000
        assertEquals(120000, p.getTotalHargaSewa());
    }
    @Test void tanggalKembaliMengikutiLamaSewa() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        LocalDate mulai = LocalDate.of(2026, 12, 1);
        service.tambahBarang(p, TestFixture.barang(), 3, mulai);
        assertEquals(mulai.plusWeeks(3), p.getDetail().get(0).getTanggalKembali());
    }
    @Test void hargaMengikutiLevelAnggota() throws Exception {
        andi.tambahPoin(300); // Gold
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 2, LocalDate.now());
        assertEquals(20000, p.getTotalHargaSewa());
    }
    @Test void barangYangSudahDipesanTidakBisaDipesanLagi() throws Exception {
        Barang b = TestFixture.barang();
        service.tambahBarang(service.buatPemesanan(andi), b, 1, LocalDate.now());
        Pemesanan lain = service.buatPemesanan(TestFixture.anggota("Sari"));
        assertThrows(BarangTidakTersediaException.class, () -> service.tambahBarang(lain, b, 1, LocalDate.now()));
        assertTrue(lain.getDetail().isEmpty());
    }
    @Test void kegagalanHitungHargaTidakMenguncikanBarang() {
        Barang tanpaTarif = new Barang(TestFixture.item(), "Hijau", 0, "Baik", "u");
        Pemesanan p = service.buatPemesanan(andi);
        assertThrows(IllegalStateException.class, () -> service.tambahBarang(p, tanpaTarif, 1, LocalDate.now()));
        assertEquals(StatusBarang.TERSEDIA, tanpaTarif.getStatus(), "barang tidak boleh terkunci bila pemesanan gagal");
    }
    @Test void lamaSewaTidakValidTidakMenguncikanBarang() {
        Barang b = TestFixture.barang();
        Pemesanan p = service.buatPemesanan(andi);
        assertThrows(IllegalArgumentException.class, () -> service.tambahBarang(p, b, 0, LocalDate.now()));
        assertEquals(StatusBarang.TERSEDIA, b.getStatus());
    }
    @Test void alurStatusNormalSampaiDikembalikan() throws Exception {
        Barang b = TestFixture.barang();
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, b, 2, LocalDate.now());
        admin.konfirmasi(p);
        assertEquals(StatusPemesanan.MENUNGGU_PEMBAYARAN, p.getStatus());
        p.ubahStatus(StatusPemesanan.SEDANG_DISIAPKAN);
        p.ubahStatus(StatusPemesanan.SEDANG_DIKIRIM);
        p.ubahStatus(StatusPemesanan.DALAM_MASA_SEWA);
        assertEquals(StatusBarangPesanan.DALAM_MASA_SEWA, p.getDetail().get(0).getStatus());

        service.selesaikanPengembalian(p, p.getDetail().get(0));
        assertEquals(StatusPemesanan.SUDAH_DIKEMBALIKAN, p.getStatus());
        assertEquals(StatusBarang.TERSEDIA, b.getStatus());
        assertEquals(2 * Pemesanan.POIN_PER_PEKAN, andi.getPoin());
    }
    @Test void statusTidakBolehLoncat() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 1, LocalDate.now());
        assertThrows(StatusTidakValidException.class, () -> p.ubahStatus(StatusPemesanan.DALAM_MASA_SEWA));
        assertThrows(StatusTidakValidException.class, () -> p.ubahStatus(StatusPemesanan.SUDAH_DIKEMBALIKAN));
        assertEquals(StatusPemesanan.SEDANG_DIKONFIRMASI, p.getStatus());
    }
    @Test void pesananKosongTidakBisaDikonfirmasi() {
        Pemesanan p = service.buatPemesanan(andi);
        assertThrows(StatusTidakValidException.class, () -> admin.konfirmasi(p));
    }
    @Test void pesananBatalTidakBisaDihidupkanLagi() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 1, LocalDate.now());
        p.batalkan();
        assertThrows(StatusTidakValidException.class, () -> admin.konfirmasi(p));
        assertThrows(StatusTidakValidException.class, p::batalkan);
    }
    @Test void pembatalanMelepasBarangDanMembatalkanDetail() throws Exception {
        Barang b = TestFixture.barang();
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, b, 1, LocalDate.now());
        p.batalkan();
        assertEquals(StatusBarang.TERSEDIA, b.getStatus());
        assertEquals(StatusBarangPesanan.BATAL, p.getDetail().get(0).getStatus());
        // barang bisa dipesan anggota lain
        assertDoesNotThrow(() -> service.tambahBarang(service.buatPemesanan(TestFixture.anggota("Sari")), b, 1, LocalDate.now()));
    }
    @Test void pesananYangSudahDikonfirmasiTidakBisaTambahBarang() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 1, LocalDate.now());
        admin.konfirmasi(p);
        Barang baru = TestFixture.barang();
        assertThrows(StatusTidakValidException.class, () -> service.tambahBarang(p, baru, 1, LocalDate.now()));
        assertEquals(StatusBarang.TERSEDIA, baru.getStatus(), "barang tidak boleh terkunci bila ditolak");
    }
    @Test void pengembalianHanyaSahSaatDalamMasaSewa() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 1, LocalDate.now());
        DetailPemesanan d = p.getDetail().get(0);
        assertThrows(StatusTidakValidException.class, () -> service.selesaikanPengembalian(p, d));
    }
    @Test void pengembalianBertahapStatusPesananMenungguSemuaBarang() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 1, LocalDate.now());
        service.tambahBarang(p, TestFixture.barang(), 3, LocalDate.now());
        admin.konfirmasi(p);
        p.ubahStatus(StatusPemesanan.SEDANG_DISIAPKAN);
        p.ubahStatus(StatusPemesanan.SEDANG_DIKIRIM);
        p.ubahStatus(StatusPemesanan.DALAM_MASA_SEWA);

        service.selesaikanPengembalian(p, p.getDetail().get(0));
        assertEquals(StatusPemesanan.DALAM_MASA_SEWA, p.getStatus(), "masih ada 1 barang yang belum kembali");
        service.selesaikanPengembalian(p, p.getDetail().get(1));
        assertEquals(StatusPemesanan.SUDAH_DIKEMBALIKAN, p.getStatus());
        assertEquals(4 * Pemesanan.POIN_PER_PEKAN, andi.getPoin());
        // pengembalian ganda ditolak
        assertThrows(StatusTidakValidException.class, () -> service.selesaikanPengembalian(p, p.getDetail().get(0)));
    }
    @Test void ongkosPengirimanDanPengembalianDijumlahkan() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 1, LocalDate.now());
        admin.konfirmasi(p);
        p.ubahStatus(StatusPemesanan.SEDANG_DISIAPKAN);
        service.tambahPengiriman(p, "K-1", "Gudang", LocalDate.now(), 10000);
        p.ubahStatus(StatusPemesanan.SEDANG_DIKIRIM);
        p.ubahStatus(StatusPemesanan.DALAM_MASA_SEWA);
        service.tambahPengembalian(p, "K-2", "Jemput", LocalDate.now(), 7500);
        assertEquals(17500, p.getOngkosTotal());
        assertEquals(2, service.getLogistik().size());
    }
    @Test void pengirimanTidakBisaDibuatSebelumPesananDisiapkan() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        assertThrows(StatusTidakValidException.class, () -> service.tambahPengiriman(p, "K-9", "Gudang", LocalDate.now(), 1));
        assertEquals(0, p.getOngkosTotal());
    }
    @Test void ongkosNegatifDitolak() {
        assertThrows(IllegalArgumentException.class, () -> service.buatPemesanan(andi).tambahOngkos(-1));
    }
}
