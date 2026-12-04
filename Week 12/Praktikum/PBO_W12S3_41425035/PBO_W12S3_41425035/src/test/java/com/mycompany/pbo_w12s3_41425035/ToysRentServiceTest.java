package com.mycompany.pbo_w12s3_41425035;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ToysRentServiceTest {
    private ToysRentService service;
    private Anggota andi;
    private Kategori kategori;

    @BeforeEach void siapkan() {
        service = new ToysRentService();
        andi = TestFixture.anggota("Andi");
        kategori = new Kategori("Stroller", 1);
    }

    // ----- keunikan data -----
    @Test void namaItemHarusUnikTanpaMemperhatikanHurufBesarKecil() throws Exception {
        service.daftarkanItem(new Item("Stroller Lipat", "Besi", 0, 3, "d", kategori));
        assertThrows(DataDuplikatException.class,
            () -> service.daftarkanItem(new Item("  stroller LIPAT ", "Alu", 0, 3, "d", kategori)));
        assertEquals(1, service.getKatalog().size());
    }
    @Test void nomorResiHarusUnik() throws Exception {
        Pemesanan p = pesananSiapKirim();
        service.tambahPengiriman(p, "RESI-1", "Gudang", LocalDate.now(), 0);
        assertThrows(DataDuplikatException.class, () -> service.tambahPengiriman(p, "RESI-1", "Gudang", LocalDate.now(), 0));
        assertEquals(1, service.getLogistik().size());
    }
    @Test void resiKosongDitolak() throws Exception {
        Pemesanan p = pesananSiapKirim();
        assertThrows(IllegalArgumentException.class, () -> service.tambahPengiriman(p, " ", "Gudang", LocalDate.now(), 0));
        assertThrows(IllegalArgumentException.class, () -> service.tambahPengiriman(p, null, "Gudang", LocalDate.now(), 0));
    }
    @Test void resiDilepasKembaliBilaPembuatanGagal() throws Exception {
        Pemesanan p = pesananSiapKirim();
        assertThrows(IllegalArgumentException.class, () -> service.tambahPengiriman(p, "RESI-X", "Gudang", LocalDate.now(), -5));
        assertDoesNotThrow(() -> service.tambahPengiriman(p, "RESI-X", "Gudang", LocalDate.now(), 5));
        assertEquals(5, p.getOngkosTotal());
    }

    // ----- review -----
    @Test void reviewDiterimaDariPenyewa() throws Exception {
        Barang b = TestFixture.barang();
        service.tambahBarang(service.buatPemesanan(andi), b, 1, LocalDate.now());
        service.tambahReview(andi, b, "Bagus");
        assertEquals(1, service.getReview().size());
        assertEquals("Bagus", service.getReview().get(0).getDeskripsi());
    }
    @Test void reviewDitolakDariAnggotaYangBelumMenyewa() {
        assertThrows(ReviewTidakValidException.class,
            () -> service.tambahReview(TestFixture.anggota("Sari"), TestFixture.barang(), "Bagus"));
        assertTrue(service.getReview().isEmpty());
    }
    @Test void reviewDitolakBilaPesananDibatalkan() throws Exception {
        Barang b = TestFixture.barang();
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, b, 1, LocalDate.now());
        p.batalkan();
        assertThrows(ReviewTidakValidException.class, () -> service.tambahReview(andi, b, "Bagus"));
    }
    @Test void reviewTidakBisaMengatasNamakanOrangLain() throws Exception {
        Barang b = TestFixture.barang();
        service.tambahBarang(service.buatPemesanan(andi), b, 1, LocalDate.now());
        assertThrows(ReviewTidakValidException.class, () -> service.tambahReview(TestFixture.anggota("Sari"), b, "Bagus"));
    }
    @Test void reviewKosongDitolak() throws Exception {
        Barang b = TestFixture.barang();
        service.tambahBarang(service.buatPemesanan(andi), b, 1, LocalDate.now());
        assertThrows(IllegalArgumentException.class, () -> service.tambahReview(andi, b, "  "));
    }

    // ----- chat -----
    @Test void chatTersimanDenganPengirim() {
        service.kirimChat(andi, "Halo admin");
        assertEquals("Halo admin", service.getChat().get(0).getKonten());
        assertSame(andi, service.getChat().get(0).getPengirim());
        assertNotNull(service.getChat().get(0).getWaktu());
    }
    @Test void chatKosongAtauTanpaPengirimDitolak() {
        assertThrows(IllegalArgumentException.class, () -> service.kirimChat(andi, ""));
        assertThrows(IllegalArgumentException.class, () -> service.kirimChat(andi, null));
        assertThrows(NullPointerException.class, () -> service.kirimChat(null, "Halo"));
        assertTrue(service.getChat().isEmpty());
    }

    // ----- encapsulation: daftar tidak bisa diubah dari luar -----
    @Test void daftarYangDikembalikanTidakBisaDimodifikasi() {
        assertThrows(UnsupportedOperationException.class, () -> service.getChat().add(null));
        assertThrows(UnsupportedOperationException.class, () -> service.getPemesanan().clear());
    }

    // ----- kategori -----
    @Test void subKategoriMemilikiIndukDanLevel() {
        Kategori induk = new Kategori("Motorik Kasar", 1), anak = new Kategori("Rumah-Rumahan", 2);
        induk.tambahSubKategori(anak);
        assertSame(induk, anak.getInduk());
        assertEquals(2, anak.getLevel());
        assertThrows(IllegalArgumentException.class, () -> new Kategori("X", 0));
    }
    @Test void itemDenganRentangUsiaTerbalikDitolak() {
        assertThrows(IllegalArgumentException.class, () -> new Item("A", "B", 5, 2, "d", kategori));
    }

    private Pemesanan pesananSiapKirim() throws Exception {
        Pemesanan p = service.buatPemesanan(andi);
        service.tambahBarang(p, TestFixture.barang(), 1, LocalDate.now());
        TestFixture.admin().konfirmasi(p);
        p.ubahStatus(StatusPemesanan.SEDANG_DISIAPKAN);
        return p;
    }
}
