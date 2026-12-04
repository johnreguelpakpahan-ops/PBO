package com.mycompany.pbo_w12s3_41425035;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BarangTest {
    @Test void hargaSewaBronzeDuaPekan() {
        assertEquals(40000, TestFixture.barang().hitungHarga(LevelKeanggotaan.BRONZE, 2));
    }
    @Test void hargaSewaSilverDanGoldSesuaiContohSoal() {
        Barang b = TestFixture.barang();
        assertEquals(15000, b.hitungHarga(LevelKeanggotaan.SILVER, 1));
        assertEquals(30000, b.hitungHarga(LevelKeanggotaan.GOLD, 3));
    }
    @Test void royaltiSesuaiLevel() {
        Barang b = TestFixture.barang();
        assertEquals(5, b.getTarif(LevelKeanggotaan.BRONZE).getRoyaltiPersen());
        assertEquals(15, b.getTarif(LevelKeanggotaan.GOLD).getRoyaltiPersen());
    }
    @Test void lamaSewaNolAtauNegatifDitolak() {
        Barang b = TestFixture.barang();
        assertThrows(IllegalArgumentException.class, () -> b.hitungHarga(LevelKeanggotaan.BRONZE, 0));
        assertThrows(IllegalArgumentException.class, () -> b.hitungHarga(LevelKeanggotaan.BRONZE, -1));
    }
    @Test void tarifBelumDiaturMelemparIllegalState() {
        Barang b = new Barang(TestFixture.item(), "Biru", 0, "Baik", "u");
        assertThrows(IllegalStateException.class, () -> b.hitungHarga(LevelKeanggotaan.GOLD, 1));
    }
    @Test void tarifTidakValidDitolak() {
        Barang b = TestFixture.barang();
        assertThrows(IllegalArgumentException.class, () -> b.aturTarif(LevelKeanggotaan.BRONZE, 101, 1000));
        assertThrows(IllegalArgumentException.class, () -> b.aturTarif(LevelKeanggotaan.BRONZE, -1, 1000));
        assertThrows(IllegalArgumentException.class, () -> b.aturTarif(LevelKeanggotaan.BRONZE, 5, -1));
        assertThrows(IllegalArgumentException.class, () -> b.aturTarif(LevelKeanggotaan.BRONZE, Double.NaN, 1000));
    }
    @Test void reservasiMengubahStatusDanTidakBisaDuaKali() throws Exception {
        Barang b = TestFixture.barang();
        assertEquals(StatusBarang.TERSEDIA, b.getStatus());
        b.reservasi();
        assertEquals(StatusBarang.DISEWA, b.getStatus());
        assertThrows(BarangTidakTersediaException.class, b::reservasi);
    }
    @Test void barangDalamPerbaikanTidakBisaDireservasi() {
        Barang b = TestFixture.barang();
        b.setStatus(StatusBarang.PERBAIKAN);
        assertThrows(BarangTidakTersediaException.class, b::reservasi);
    }
    @Test void lepasHanyaMengembalikanBarangYangDisewa() throws Exception {
        Barang b = TestFixture.barang();
        b.setStatus(StatusBarang.PERBAIKAN);
        b.lepas();
        assertEquals(StatusBarang.PERBAIKAN, b.getStatus(), "barang perbaikan tidak boleh otomatis tersedia");
        b.setStatus(StatusBarang.TERSEDIA);
        b.reservasi();
        b.lepas();
        assertEquals(StatusBarang.TERSEDIA, b.getStatus());
    }
    @Test void idBarangBerurutan() {
        Barang a = TestFixture.barang(), b = TestFixture.barang();
        assertEquals(a.getId() + 1, b.getId());
    }
}
