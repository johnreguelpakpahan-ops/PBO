/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w13s2_41425035; 

import java.sql.*;
import java.util.Scanner;

public class crud {

    // Scanner dibuat satu kali dan dipakai semua method
    static Scanner input = new Scanner(System.in);

    // Garis pemisah supaya sama dengan contoh tampilan di soal
    static final String GARIS = "============================================================";

    public static void main(String[] args) {
        int pilihan;
        do {
            // Menu utama
            System.out.println("\n=== MENU BARANG ===");
            System.out.println("1. Cari berdasarkan kode");
            System.out.println("2. Cari berdasarkan nama");
            System.out.println("3. Tambah barang");
            System.out.println("4. Ubah barang");
            System.out.println("5. Hapus barang");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            try {
                pilihan = Integer.parseInt(input.nextLine());

                switch (pilihan) {
                    case 1: cari_by_kode(); break;
                    case 2: cari_by_nama(); break;
                    case 3: tambah_barang(); break;
                    case 4: ubah_barang(); break;
                    case 5: hapus_barang(); break;
                    case 0: System.out.println("Selesai."); break;
                    default: System.out.println("Pilihan tidak valid.");
                }
            } catch (SQLException ex) {
                // Error dari database (koneksi gagal, kode duplikat, dll)
                System.out.println("Terjadi error database: " + ex.getMessage());
                pilihan = -1;
            } catch (NumberFormatException ex) {
                // Error kalau input angka diisi huruf
                System.out.println("Input angka tidak valid.");
                pilihan = -1;
            }
        } while (pilihan != 0);
    }

    // ------------------------------------------------------------
    // Soal 1: cari barang berdasarkan kode
    // ------------------------------------------------------------
    static void cari_by_kode() throws SQLException {
        System.out.print("Input Kode barang : ");
        String kode = input.nextLine();

        // ? adalah parameter yang diisi lewat setString (aman dari SQL injection)
        String query = "SELECT * FROM barang WHERE kode = ?";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, kode);          // isi ? ke-1
            tampil_hasil(stmt.executeQuery()); // jalankan SELECT lalu tampilkan
        }
    }

    // ------------------------------------------------------------
    // Soal 2: cari barang berdasarkan nama (sebagian kata cukup)
    // ------------------------------------------------------------
    static void cari_by_nama() throws SQLException {
        System.out.print("Input Nama barang : ");
        String nama = input.nextLine();

        // LIKE dipakai agar "Pintu" menemukan "Kulkas 2 Pintu Samsung"
        String query = "SELECT * FROM barang WHERE nama LIKE ?";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, "%" + nama + "%"); // % artinya "teks apa saja"
            tampil_hasil(stmt.executeQuery());
        }
    }

    // Method bantu: menampilkan isi ResultSet sesuai format soal.
    // Dipakai oleh soal 1 dan 2 agar tidak menulis kode yang sama dua kali.
    static void tampil_hasil(ResultSet rs) throws SQLException {
        int jumlah = 0; // menghitung jumlah barang yang ditemukan

        System.out.println(GARIS);
        System.out.println("DAFTAR BARANG");
        System.out.println(GARIS);

        // rs.next() maju ke baris berikutnya, false kalau sudah habis
        while (rs.next()) {
            System.out.println("Kode barang : " + rs.getString("kode"));
            System.out.println("Nama barang : " + rs.getString("nama"));
            System.out.println("Kategori    : " + rs.getString("kategori"));
            System.out.println("Harga beli  : " + rs.getDouble("hargabeli"));
            System.out.println("Harga jual  : " + rs.getDouble("hargajual"));
            System.out.println("Stok        : " + rs.getInt("stok"));
            jumlah++;
        }

        System.out.println(GARIS);
        System.out.println("Jumlah barang: " + jumlah);
        System.out.println(GARIS);
        rs.close(); // tutup ResultSet
    }

    // ------------------------------------------------------------
    // Soal 3: menambahkan data (INSERT)
    // ------------------------------------------------------------
    static void tambah_barang() throws SQLException {
        // Baca data dari keyboard
        System.out.print("Kode barang  : ");
        String kode = input.nextLine();
        System.out.print("Nama barang  : ");
        String nama = input.nextLine();
        System.out.print("Kategori     : ");
        String kategori = input.nextLine();
        System.out.print("Harga beli   : ");
        double hargaBeli = Double.parseDouble(input.nextLine());
        System.out.print("Harga jual   : ");
        double hargaJual = Double.parseDouble(input.nextLine());
        System.out.print("Stok         : ");
        int stok = Integer.parseInt(input.nextLine());

        String query = "INSERT INTO barang(kode, nama, kategori, hargabeli, hargajual, stok) "
                     + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            // Urutan setXxx harus sama dengan urutan tanda ?
            stmt.setString(1, kode);
            stmt.setString(2, nama);
            stmt.setString(3, kategori);
            stmt.setDouble(4, hargaBeli);
            stmt.setDouble(5, hargaJual);
            stmt.setInt(6, stok);

            // executeUpdate mengembalikan jumlah baris yang terpengaruh
            int hasil = stmt.executeUpdate();
            System.out.println(hasil > 0 ? "Data berhasil ditambahkan." : "Data gagal ditambahkan.");
        }
    }

    // ------------------------------------------------------------
    // Soal 4: mengubah data (UPDATE)
    // ------------------------------------------------------------
    static void ubah_barang() throws SQLException {
        System.out.print("Kode barang yang diubah : ");
        String kode = input.nextLine();
        System.out.print("Nama baru       : ");
        String nama = input.nextLine();
        System.out.print("Kategori baru   : ");
        String kategori = input.nextLine();
        System.out.print("Harga beli baru : ");
        double hargaBeli = Double.parseDouble(input.nextLine());
        System.out.print("Harga jual baru : ");
        double hargaJual = Double.parseDouble(input.nextLine());
        System.out.print("Stok baru       : ");
        int stok = Integer.parseInt(input.nextLine());

        // WHERE kode = ? wajib ada, kalau tidak semua baris ikut berubah
        String query = "UPDATE barang SET nama = ?, kategori = ?, hargabeli = ?, "
                     + "hargajual = ?, stok = ? WHERE kode = ?";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, nama);
            stmt.setString(2, kategori);
            stmt.setDouble(3, hargaBeli);
            stmt.setDouble(4, hargaJual);
            stmt.setInt(5, stok);
            stmt.setString(6, kode); // ? terakhir milik WHERE

            int hasil = stmt.executeUpdate();
            // hasil 0 artinya tidak ada baris dengan kode tersebut
            System.out.println(hasil > 0 ? "Data berhasil diubah." : "Kode barang tidak ditemukan.");
        }
    }

    // ------------------------------------------------------------
    // Soal 5: menghapus data (DELETE)
    // ------------------------------------------------------------
    static void hapus_barang() throws SQLException {
        System.out.print("Kode barang yang dihapus : ");
        String kode = input.nextLine();

        // WHERE wajib ada, kalau tidak seluruh isi tabel terhapus
        String query = "DELETE FROM barang WHERE kode = ?";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, kode);

            int hasil = stmt.executeUpdate();
            System.out.println(hasil > 0 ? "Data berhasil dihapus." : "Kode barang tidak ditemukan.");
        }
    }
}