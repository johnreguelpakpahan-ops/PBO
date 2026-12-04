package com.mycompany.pbo_w12s3_41425035;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class AnggotaTest {
    // LevelKeanggotaan adalah enum (state global), jadi nilai aslinya dipulihkan setelah setiap test.
    @AfterEach void pulihkanMasterLevel() {
        LevelKeanggotaan.BRONZE.setMinimumPoin(0);
        LevelKeanggotaan.SILVER.setMinimumPoin(100);
        LevelKeanggotaan.GOLD.setMinimumPoin(300);
    }

    @Test void anggotaBaruBronzeDenganPoinNol() {
        Anggota a = TestFixture.anggota("Andi");
        assertEquals(0, a.getPoin());
        assertEquals(LevelKeanggotaan.BRONZE, a.getLevel());
    }
    @Test void levelNaikSesuaiBatasPoin() {
        Anggota a = TestFixture.anggota("Andi");
        a.tambahPoin(99);  assertEquals(LevelKeanggotaan.BRONZE, a.getLevel());
        a.tambahPoin(1);   assertEquals(LevelKeanggotaan.SILVER, a.getLevel()); // tepat di batas 100
        a.tambahPoin(199); assertEquals(LevelKeanggotaan.SILVER, a.getLevel());
        a.tambahPoin(1);   assertEquals(LevelKeanggotaan.GOLD, a.getLevel());   // tepat di batas 300
    }
    @Test void poinNegatifDitolak() {
        assertThrows(IllegalArgumentException.class, () -> TestFixture.anggota("Andi").tambahPoin(-1));
    }
    @Test void managemenBolehMengubahBatasLevel() {
        LevelKeanggotaan.SILVER.setMinimumPoin(10);
        Anggota a = TestFixture.anggota("Andi");
        a.tambahPoin(10);
        assertEquals(LevelKeanggotaan.SILVER, a.getLevel());
        assertThrows(IllegalArgumentException.class, () -> LevelKeanggotaan.SILVER.setMinimumPoin(-5));
    }
    @Test void alamatDenganNamaSamaDiganti() {
        Anggota a = TestFixture.anggota("Andi");
        a.tambahAlamat(new Alamat("Rumah", "Jl. A", "1", "Medan", "20111"));
        a.tambahAlamat(new Alamat("Rumah", "Jl. B", "2", "Medan", "20112"));
        assertEquals(1, a.getDaftarAlamat().size());
        assertTrue(a.getAlamat("Rumah").toString().contains("Jl. B"));
    }
    @Test void alamatTidakDitemukanMelemparException() {
        assertThrows(IllegalArgumentException.class, () -> TestFixture.anggota("Andi").getAlamat("Kantor"));
    }
    @Test void alamatTanpaNamaDitolak() {
        assertThrows(IllegalArgumentException.class, () -> new Alamat(" ", "J", "1", "K", "1"));
    }
    @Test void penggunaDenganDataTidakValidDitolak() {
        LocalDate lahir = LocalDate.of(2000, 1, 1);
        assertThrows(IllegalArgumentException.class, () -> new Anggota("", "a@b.com", lahir, "1", "1"));
        assertThrows(IllegalArgumentException.class, () -> new Anggota("A", "bukan-email", lahir, "1", "1"));
        assertThrows(IllegalArgumentException.class, () -> new Anggota("A", null, lahir, "1", "1"));
        assertThrows(IllegalArgumentException.class, () -> new Anggota("A", "a@b.com", LocalDate.now().plusDays(1), "1", "1"));
    }
    @Test void polymorphismGetPeran() {
        Pengguna p1 = TestFixture.anggota("Andi"), p2 = TestFixture.admin();
        assertEquals("Anggota", p1.getPeran());
        assertEquals("Admin", p2.getPeran());
    }
}
