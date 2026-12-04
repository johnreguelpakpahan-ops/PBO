package com.mycompany.pbo_w12s3_41425035;

import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class PenyimpananDataTest {
    @TempDir Path folder; // folder sementara yang otomatis dihapus JUnit setelah test

    @AfterEach void pulihkanMasterLevel() {
        LevelKeanggotaan.BRONZE.setMinimumPoin(0);
        LevelKeanggotaan.SILVER.setMinimumPoin(100);
        LevelKeanggotaan.GOLD.setMinimumPoin(300);
    }

    @Test void chatDisimpanDanDibacaKembaliTermasukKarakterKhusus() throws Exception {
        Anggota a = TestFixture.anggota("Andi");
        List<Chat> chat = List.of(
            new Chat(a, "Halo\nbaris kedua\tdengan tab dan \\ backslash"),
            new Chat(TestFixture.admin(), "Siap, kami proses 👍"));
        Path file = folder.resolve("chat.txt");
        PenyimpananData.simpanChat(chat, file);

        List<PenyimpananData.ChatRecord> hasil = PenyimpananData.muatChat(file);
        assertEquals(2, hasil.size());
        assertEquals("Andi", hasil.get(0).pengirim());
        assertEquals("Halo\nbaris kedua\tdengan tab dan \\ backslash", hasil.get(0).konten());
        assertEquals("Siap, kami proses 👍", hasil.get(1).konten());
        assertEquals(chat.get(0).getWaktu(), hasil.get(0).waktu());
        assertEquals(2, Files.readAllLines(file, StandardCharsets.UTF_8).size(), "satu chat harus tetap satu baris");
    }
    @Test void riwayatChatKosongMenghasilkanFileKosong() throws Exception {
        Path file = folder.resolve("kosong.txt");
        PenyimpananData.simpanChat(List.of(), file);
        assertTrue(PenyimpananData.muatChat(file).isEmpty());
    }
    @Test void membacaFileYangTidakAdaMelemparIOException() {
        assertThrows(NoSuchFileException.class, () -> PenyimpananData.muatChat(folder.resolve("tidak-ada.txt")));
    }
    @Test void menulisKeFolderYangTidakAdaMelemparIOException() {
        assertThrows(IOException.class, () -> PenyimpananData.simpanChat(List.of(), folder.resolve("nope/chat.txt")));
    }
    @Test void fileChatRusakMelemparIOExceptionBukanCrash() throws Exception {
        Path rusak = folder.resolve("rusak.txt");
        Files.writeString(rusak, "ini bukan format chat\n");
        assertThrows(IOException.class, () -> PenyimpananData.muatChat(rusak));
        Files.writeString(rusak, "bukan-tanggal\tAndi\tHalo\n");
        assertThrows(IOException.class, () -> PenyimpananData.muatChat(rusak));
    }

    @Test void masterLevelDisimpanDanDimuatKembali() throws Exception {
        Path file = folder.resolve("level.dat");
        LevelKeanggotaan.SILVER.setMinimumPoin(150);
        LevelKeanggotaan.GOLD.setMinimumPoin(450);
        PenyimpananData.simpanMasterLevel(file);

        LevelKeanggotaan.SILVER.setMinimumPoin(1); // ubah dulu agar terbukti nilainya benar-benar dimuat dari file
        LevelKeanggotaan.GOLD.setMinimumPoin(2);
        PenyimpananData.muatMasterLevel(file);
        assertEquals(150, LevelKeanggotaan.SILVER.getMinimumPoin());
        assertEquals(450, LevelKeanggotaan.GOLD.getMinimumPoin());
    }
    @Test void fileBinerBukanMilikToysRentDitolakTanpaMengubahData() throws Exception {
        Path asing = folder.resolve("asing.dat");
        Files.write(asing, new byte[] {1, 2, 3, 4, 5, 6, 7, 8});
        assertThrows(IOException.class, () -> PenyimpananData.muatMasterLevel(asing));
        assertEquals(100, LevelKeanggotaan.SILVER.getMinimumPoin());
    }
    @Test void fileBinerTerpotongDitolakTanpaMengubahData() throws Exception {
        Path file = folder.resolve("level.dat");
        PenyimpananData.simpanMasterLevel(file);
        byte[] utuh = Files.readAllBytes(file);
        Path terpotong = folder.resolve("terpotong.dat");
        Files.write(terpotong, java.util.Arrays.copyOf(utuh, utuh.length - 3));
        assertThrows(IOException.class, () -> PenyimpananData.muatMasterLevel(terpotong));
        assertEquals(300, LevelKeanggotaan.GOLD.getMinimumPoin());
    }
    @Test void masterLevelDenganUrutanTidakMasukAkalDitolak() throws Exception {
        Path file = folder.resolve("level.dat");
        try (DataOutputStream out = new DataOutputStream(Files.newOutputStream(file))) {
            out.writeInt(0x544F5953); out.writeInt(3);
            out.writeUTF("BRONZE"); out.writeInt(0);
            out.writeUTF("SILVER"); out.writeInt(500);
            out.writeUTF("GOLD");   out.writeInt(100); // Gold < Silver
        }
        assertThrows(IOException.class, () -> PenyimpananData.muatMasterLevel(file));
        assertEquals(100, LevelKeanggotaan.SILVER.getMinimumPoin(), "data lama tidak boleh berubah");
    }

    @Test void laporanBerisiInformasiPemesanan() throws Exception {
        ToysRentService service = new ToysRentService();
        Anggota a = TestFixture.anggota("Andi");
        Pemesanan p = service.buatPemesanan(a);
        service.tambahBarang(p, TestFixture.barang(), 2, LocalDate.of(2026, 12, 1));
        Path file = folder.resolve("laporan.txt");
        PenyimpananData.simpanLaporan(p, file);

        String isi = Files.readString(file);
        assertTrue(isi.contains(p.getId()));
        assertTrue(isi.contains("Andi"));
        assertTrue(isi.contains("2026-12-15")); // tanggal kembali = 1 Des + 2 pekan
        assertTrue(isi.contains("40.000"));
    }
    @Test void laporanKeFolderTidakAdaMelemparIOException() {
        Pemesanan p = new ToysRentService().buatPemesanan(TestFixture.anggota("Andi"));
        assertThrows(IOException.class, () -> PenyimpananData.simpanLaporan(p, folder.resolve("x/y.txt")));
    }
}
