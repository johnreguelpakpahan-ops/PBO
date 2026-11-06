/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pbo_w9s3_41425035;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*
 * Bagian 2 - Stream I/O Dasar.
 * Format setiap baris data.txt: Nama,Usia,Jurusan
 */
public class FileIOExample {
    private static final String FILE_NAME = "data.txt";

    public static void main(String[] args) {
        // Buat file contoh hanya jika file belum tersedia agar data lama tidak tertimpa.
        createSampleFileIfNeeded(FILE_NAME);

        System.out.println("=== ISI FILE ===");
        readFile(FILE_NAME);

        System.out.println("\n=== RATA-RATA USIA ===");
        try {
            double average = calculateAverageAge(FILE_NAME);
            System.out.printf("Rata-rata usia: %.2f tahun%n", average);
        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
        }

        // Contoh menambahkan satu data tanpa menghapus isi file sebelumnya.
        appendData(FILE_NAME, "Dina,21,Information Systems");
        System.out.println("\n=== ISI FILE SETELAH PENAMBAHAN DATA ===");
        readFile(FILE_NAME);
    }

    /* Membuat data contoh hanya jika file belum ada. */
    public static void createSampleFileIfNeeded(String filename) {
        java.io.File file = new java.io.File(filename);
        if (file.exists()) {
            System.out.println("File " + filename + " sudah ada; data lama dipertahankan.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Alex,25,Computer Science");
            writer.newLine();
            writer.write("Bob,30,Mathematics");
            writer.newLine();
            writer.write("Charlie,22,Physics");
            writer.newLine();
            System.out.println("File contoh berhasil dibuat: " + filename);
        } catch (IOException e) {
            System.out.println("Gagal membuat file: " + e.getMessage());
        }
    }

    /* Membaca dan menampilkan seluruh baris dari file. */
    public static void readFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println(lineNumber + ". " + line);
                lineNumber++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan: " + filename);
        } catch (IOException e) {
            System.out.println("Kesalahan saat membaca file: " + e.getMessage());
        }
    }

    /* Menghitung rata-rata usia dari baris dengan format Nama,Usia,Jurusan. */
    public static double calculateAverageAge(String filename)
            throws IOException, FileNotFoundException {
        int totalAge = 0;
        int validRecords = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] fields = line.split(",", -1);
                if (fields.length < 2) {
                    System.out.println("Baris dilewati karena format tidak valid: " + line);
                    continue;
                }

                try {
                    int age = Integer.parseInt(fields[1].trim());
                    if (age < 0) {
                        System.out.println("Usia negatif dilewati: " + line);
                        continue;
                    }
                    totalAge += age;
                    validRecords++;
                } catch (NumberFormatException e) {
                    // Kesalahan konversi angka ditangani khusus agar program tetap berjalan.
                    System.out.println("Usia bukan angka, baris dilewati: " + line);
                }
            }
        }

        if (validRecords == 0) {
            throw new IOException("Tidak ada data usia yang valid.");
        }
        return (double) totalAge / validRecords;
    }

    /* Menambahkan data di akhir file; append=true menjaga isi lama tetap ada. */
    public static void appendData(String filename, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(data);
            writer.newLine();
            System.out.println("Data berhasil ditambahkan.");
        } catch (IOException e) {
            System.out.println("Gagal menambahkan data: " + e.getMessage());
        }
    }
}
/*
1. Apa keuntungan menggunakan try-with-resources?
Jawaban:
Keuntungan menggunakan try-with-resources adalah resource seperti file dan stream akan ditutup 
secara otomatis setelah proses selesai. Hal ini membantu menghindari kebocoran resource, mengurangi kesalahan program,
dan membuat kode lebih sederhana.

2. Mengapa perlu menangani FileNotFoundException dan IOException secara terpisah?
Jawaban:
Karena keduanya memiliki fungsi yang berbeda. FileNotFoundException terjadi ketika file yang 
ingin dibuka tidak ditemukan atau tidak dapat diakses. Sedangkan IOException merupakan exception umum yang 
terjadi ketika terdapat kesalahan dalam proses membaca atau menulis file. Penanganan secara terpisah membuat kesalahan 
lebih mudah diketahui dan diperbaiki.

3. Apa yang terjadi jika file data.txt sudah ada sebelum program dijalankan?
Jawaban:
Jika file data.txt sudah ada, program dapat membaca isi file tersebut. Namun, jika menggunakan
FileWriter tanpa mode append, isi file lama akan tertimpa. Jika menggunakan FileWriter("data.txt", true),
data baru akan ditambahkan tanpa menghapus isi sebelumnya.
*/