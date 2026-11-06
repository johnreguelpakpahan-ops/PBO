package galacticlibrary;

import galacticlibrary.models.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Output Awal Identitas ---
        System.out.println("=== UTS PBO - Galactic Library System ===");
        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();
        System.out.println("NIM: " + nim + " | Nama: " + nama);
        System.out.println();
        
        // =====================================================================
        // Part 1: Input & Array
        // =====================================================================
        System.out.println("--- Part 1: Input & Array ---");
        System.out.print("Masukkan jumlah koleksi: ");
        int jumlahKoleksi = scanner.nextInt();
        scanner.nextLine(); // membersihkan newline buffer

        // Part 1: Menggunakan array sederhana
        String[] judulArray = new String[jumlahKoleksi];
        String[] penulisArray = new String[jumlahKoleksi];
        int[] hargaArray = new int[jumlahKoleksi];

        for (int i = 0; i < jumlahKoleksi; i++) {
            System.out.println("Input Koleksi ke-" + (i + 1));
            System.out.print("Judul: ");
            judulArray[i] = scanner.nextLine();
            System.out.print("Penulis: ");
            penulisArray[i] = scanner.nextLine();
            
            // Part 5 diintegrasikan di sini untuk validasi input harga
            boolean hargaValid = false;
            while(!hargaValid) {
                try {
                    System.out.print("Harga: ");
                    int harga = scanner.nextInt();
                    if (harga < 0) {
                        // Melempar custom exception jika harga negatif
                        throw new InvalidDataException("Harga tidak boleh negatif!");
                    }
                    hargaArray[i] = harga;
                    hargaValid = true;
                } catch (InvalidDataException e) {
                    System.out.println("Error: " + e.getMessage());
                    System.out.print("Masukkan ulang harga: ");
                } catch (InputMismatchException e) {
                    System.out.println("Error: Input harus berupa angka!");
                    scanner.next(); // clear invalid input
                }
            }
            scanner.nextLine(); // membersihkan newline buffer
        }
        
        System.out.println("\nDaftar Koleksi (array sederhana):");
        for (int i = 0; i < jumlahKoleksi; i++) {
            System.out.println((i + 1) + ". " + judulArray[i] + " | " + penulisArray[i] + " | " + hargaArray[i]);
        }
        System.out.println();
        
        // =====================================================================
        // Part 2: Class & Object
        // =====================================================================
        System.out.println("--- Part 2: Class & Object ---");
        
        // Part 2: Instansiasi array objek Koleksi dari data Part 1
        Koleksi[] koleksiObjekArray = new Koleksi[jumlahKoleksi];
        for (int i = 0; i < jumlahKoleksi; i++) {
            koleksiObjekArray[i] = new Koleksi(judulArray[i], penulisArray[i], hargaArray[i]);
        }

        System.out.println("Daftar Koleksi (objek Koleksi):");
        for (int i = 0; i < jumlahKoleksi; i++) {
            // Memanggil method toString() secara implisit
            System.out.println((i + 1) + ". " + koleksiObjekArray[i]);
        }
        System.out.println();

        // Cek jika jumlah koleksi cukup untuk demonstrasi Part 3 & 4
        if (jumlahKoleksi < 2) {
             System.out.println("--- Part 3 & 4 membutuhkan minimal 2 data koleksi untuk demonstrasi ---");
        } else {
            // =====================================================================
            // Part 3: Inheritance & Encapsulation
            // =====================================================================
            System.out.println("--- Part 3: Inheritance & Encapsulation ---");
            
            // Part 3: Membuat instance dari class turunan
            KoleksiCetak koleksiCetak = new KoleksiCetak(judulArray[0], penulisArray[0], hargaArray[0], 320, 500);
            KoleksiDigital koleksiDigital = new KoleksiDigital(judulArray[1], penulisArray[1], hargaArray[1], 5, "pdf");

            System.out.println("Detail KoleksiCetak:");
            System.out.println("Judul=" + koleksiCetak.getJudul() + "; Halaman=" + koleksiCetak.getJumlahHalaman() + "; Berat=" + koleksiCetak.getBeratGram() + "g");
            
            System.out.println("Detail KoleksiDigital:");
            System.out.println("Judul=" + koleksiDigital.getJudul() + "; Ukuran=" + koleksiDigital.getUkuranFileMB() + "MB; Format=" + koleksiDigital.getFormatFile());
            System.out.println();
            
            // =====================================================================
            // Part 4: Polymorphism Demo
            // =====================================================================
            System.out.println("--- Part 4: Polymorphism Demo ---");
            
            // Part 4: Membuat array dari abstract class (superclass)
            ItemPerpustakaan[] items = new ItemPerpustakaan[2];
            items[0] = koleksiCetak;    // diisi objek subclass
            items[1] = koleksiDigital;   // diisi objek subclass

            // Part 4: Polymorphism in action!
            // Loop memanggil method infoItem() dari objek yang berbeda
            for (int i = 0; i < items.length; i++) {
                System.out.print("Item " + (i + 1) + ": ");
                items[i].infoItem(); // Method yang dipanggil sesuai dengan objek aslinya
                System.out.println();
            }
            System.out.println();
        }

        // =====================================================================
        // Part 5: Exception Handling (Simulasi Tambahan)
        // =====================================================================
        System.out.println("--- Part 5: Exception Handling ---");
        System.out.println("Simulasi validasi input data:");
        
        // Simulasi input harga
        getValidHarga(scanner);
        
        // Simulasi input halaman
        getValidHalaman(scanner);
        
        // Simulasi input format file
        getValidFormat(scanner);

        System.out.println("\nSemua data berhasil disimpan tanpa error kritis.");
        System.out.println("\n=== End of Program ===");
        
        scanner.close();
    }
    
    // Part 5: Helper method untuk validasi input harga
    private static void getValidHarga(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Input harga: ");
                String input = scanner.nextLine();
                int harga = Integer.parseInt(input);
                if (harga < 0) {
                    throw new InvalidDataException("Harga tidak boleh negatif!");
                }
                System.out.println("Input harga: " + harga + " <- Data valid.");
                break;
            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Input harus berupa angka!");
            }
        }
    }

    // Part 5: Helper method untuk validasi input halaman
    private static void getValidHalaman(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Input halaman: ");
                String input = scanner.nextLine();
                int halaman = Integer.parseInt(input);
                if (halaman <= 0) {
                    throw new InvalidDataException("Jumlah halaman harus lebih dari 0!");
                }
                System.out.println("Input halaman: " + halaman + " <- Data valid.");
                break;
            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Input harus berupa angka!");
            }
        }
    }
    
    // Part 5: Helper method untuk validasi input format file
    private static void getValidFormat(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Input format file: ");
                String format = scanner.nextLine();
                if (format.trim().isEmpty()) {
                    throw new InvalidDataException("Format file tidak boleh kosong!");
                }
                System.out.println("Input format file: " + format + " <- Data valid.");
                break;
            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}