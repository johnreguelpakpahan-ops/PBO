/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w9s3_41425035;

/**
 *
 * @author User
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class CSVProcessor {

    public static void main(String[] args) {

        String filename = "mahasiswa.csv";

        int totalUsia = 0;
        int jumlahMahasiswa = 0;
        int usiaTertinggi = Integer.MIN_VALUE;
        int usiaTerendah = Integer.MAX_VALUE;

        // Membaca file CSV
        try (BufferedReader reader =
             new BufferedReader(new FileReader(filename))) {

            String line;

            // Melewati baris header
            reader.readLine();

            // Membaca data satu per satu
            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                try {
                    // Mengambil kolom usia
                    int usia = Integer.parseInt(data[1].trim());

                    // Menghitung total dan jumlah mahasiswa
                    totalUsia += usia;
                    jumlahMahasiswa++;

                    // Mencari usia tertinggi dan terendah
                    if (usia > usiaTertinggi) {
                        usiaTertinggi = usia;
                    }

                    if (usia < usiaTerendah) {
                        usiaTerendah = usia;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Data usia tidak valid!");
                }
            }

            // Menghitung dan menampilkan statistik
            if (jumlahMahasiswa > 0) {

                double rataRata =
                    (double) totalUsia / jumlahMahasiswa;

                System.out.println("===== SUMMARY STATISTICS =====");
                System.out.println("Jumlah mahasiswa: " + jumlahMahasiswa);
                System.out.println("Total usia: " + totalUsia);
                System.out.println("Rata-rata usia: " + rataRata);
                System.out.println("Usia tertinggi: " + usiaTertinggi);
                System.out.println("Usia terendah: " + usiaTerendah);

            } else {
                System.out.println("Tidak ada data mahasiswa yang valid.");
            }

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}

