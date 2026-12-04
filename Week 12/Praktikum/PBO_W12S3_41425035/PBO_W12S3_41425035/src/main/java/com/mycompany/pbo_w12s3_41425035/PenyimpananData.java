package com.mycompany.pbo_w12s3_41425035;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.*;

/**
 * I/O Stream ToysRent:
 *  - Character stream (BufferedWriter/BufferedReader/PrintWriter): riwayat chat & laporan pemesanan (teks).
 *  - Byte stream (DataOutputStream/DataInputStream): master data level keanggotaan (biner).
 * Semua stream memakai try-with-resources sehingga selalu ditutup, walaupun terjadi exception.
 */
public final class PenyimpananData {
    private static final int MAGIC = 0x544F5953; // penanda awal file biner ("TOYS")
    private PenyimpananData() {}

    /** Data chat hasil baca file (pengirim berupa nama, karena objek Pengguna tidak ikut disimpan). */
    public record ChatRecord(LocalDateTime waktu, String pengirim, String konten) {}

    // ---------- Character stream: riwayat chat ----------
    public static void simpanChat(List<Chat> daftar, Path file) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            for (Chat c : daftar) {
                // satu chat = satu baris; pemisah TAB; karakter khusus di-escape agar baris tidak rusak
                w.write(c.getWaktu() + "\t" + escape(c.getPengirim().getNamaLengkap()) + "\t" + escape(c.getKonten()));
                w.newLine();
            }
        }
    }

    public static List<ChatRecord> muatChat(Path file) throws IOException {
        List<ChatRecord> hasil = new ArrayList<>();
        try (BufferedReader r = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String baris;
            int nomor = 0;
            while ((baris = r.readLine()) != null) {
                nomor++;
                if (baris.isBlank()) continue;
                String[] bagian = baris.split("\t", -1);
                if (bagian.length != 3) throw new IOException("Format chat rusak pada baris " + nomor);
                try {
                    hasil.add(new ChatRecord(LocalDateTime.parse(bagian[0]), unescape(bagian[1]), unescape(bagian[2])));
                } catch (DateTimeParseException e) {
                    throw new IOException("Tanggal chat rusak pada baris " + nomor, e);
                }
            }
        }
        return hasil;
    }

    // ---------- Character stream: laporan pemesanan ----------
    public static void simpanLaporan(Pemesanan p, Path file) throws IOException {
        Locale id = Locale.forLanguageTag("id-ID");
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(file, StandardCharsets.UTF_8))) {
            out.println("LAPORAN PEMESANAN " + p.getId());
            out.println("Anggota : " + p.getAnggota().getNamaLengkap() + " (" + p.getAnggota().getLevel().getNama() + ")");
            out.println("Status  : " + p.getStatus());
            out.println("Detail barang:");
            for (DetailPemesanan d : p.getDetail()) {
                out.printf(id, "- %s | %s s.d. %s | Rp%,.0f | %s%n", d.getBarang(),
                        d.getTanggalSewa(), d.getTanggalKembali(), d.getHargaSewa(), d.getStatus());
            }
            out.printf(id, "Total sewa : Rp%,.0f%n", p.getTotalHargaSewa());
            out.printf(id, "Total ongkos: Rp%,.0f%n", p.getOngkosTotal());
            if (out.checkError()) throw new IOException("Gagal menulis laporan: " + file); // PrintWriter menelan IOException
        }
    }

    // ---------- Byte stream: master level keanggotaan ----------
    public static void simpanMasterLevel(Path file) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(file)))) {
            out.writeInt(MAGIC);
            out.writeInt(LevelKeanggotaan.values().length);
            for (LevelKeanggotaan l : LevelKeanggotaan.values()) {
                out.writeUTF(l.name());
                out.writeInt(l.getMinimumPoin());
            }
        }
    }

    public static void muatMasterLevel(Path file) throws IOException {
        Map<LevelKeanggotaan, Integer> dibaca = new EnumMap<>(LevelKeanggotaan.class);
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(Files.newInputStream(file)))) {
            if (in.readInt() != MAGIC) throw new IOException("Bukan file master level ToysRent.");
            int jumlah = in.readInt();
            if (jumlah < 0 || jumlah > LevelKeanggotaan.values().length)
                throw new IOException("Jumlah level tidak valid: " + jumlah);
            for (int i = 0; i < jumlah; i++) {
                String nama = in.readUTF();
                int minimum = in.readInt();
                if (minimum < 0) throw new IOException("Minimum poin negatif untuk level " + nama);
                try {
                    dibaca.put(LevelKeanggotaan.valueOf(nama), minimum);
                } catch (IllegalArgumentException e) {
                    throw new IOException("Level tidak dikenal: " + nama, e);
                }
            }
        } // EOFException (file terpotong) juga turunan IOException dan ikut naik ke pemanggil
        // Semua data divalidasi dulu; baru diterapkan, supaya file rusak tidak mengubah setengah data.
        if (dibaca.size() != LevelKeanggotaan.values().length) throw new IOException("Data level tidak lengkap.");
        if (dibaca.get(LevelKeanggotaan.BRONZE) > dibaca.get(LevelKeanggotaan.SILVER)
                || dibaca.get(LevelKeanggotaan.SILVER) > dibaca.get(LevelKeanggotaan.GOLD))
            throw new IOException("Urutan minimum poin level tidak masuk akal.");
        dibaca.forEach(LevelKeanggotaan::setMinimumPoin);
    }

    // ---------- util escape ----------
    private static String escape(String s) {
        return s.replace("\\", "\\\\").replace("\t", "\\t").replace("\n", "\\n").replace("\r", "\\r");
    }
    private static String unescape(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\' && i + 1 < s.length()) {
                char n = s.charAt(++i);
                sb.append(switch (n) { case 't' -> '\t'; case 'n' -> '\n'; case 'r' -> '\r'; default -> n; });
            } else sb.append(c);
        }
        return sb.toString();
    }
}
