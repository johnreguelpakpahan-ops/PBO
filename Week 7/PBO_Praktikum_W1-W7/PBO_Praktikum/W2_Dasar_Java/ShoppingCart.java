import java.util.Scanner;
// Sesi 3 latihan 2: daftar belanja pakai array
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String[] item = new String[50];
        int n = 0, pilih;
        do {
            System.out.println("\n=== Daftar Belanja ===\n1. Tambah\n2. Hapus\n3. Tampilkan\n4. Cari\n5. Keluar");
            System.out.print("Pilihan: "); pilih = Integer.parseInt(in.nextLine());
            if (pilih == 1) {
                System.out.print("Item: "); item[n++] = in.nextLine(); System.out.println("Ditambahkan!");
            } else if (pilih == 2) {
                System.out.print("Posisi: "); int p = Integer.parseInt(in.nextLine());
                if (p < 1 || p > n) System.out.println("Posisi tidak valid");
                else { for (int i = p - 1; i < n - 1; i++) item[i] = item[i + 1]; n--; System.out.println("Dihapus!"); }
            } else if (pilih == 3) {
                for (int i = 0; i < n; i++) System.out.println((i + 1) + ". " + item[i]);
            } else if (pilih == 4) {
                System.out.print("Cari: "); String c = in.nextLine(); boolean ada = false;
                for (int i = 0; i < n; i++) if (item[i].equalsIgnoreCase(c)) { System.out.println("Ditemukan di posisi " + (i + 1)); ada = true; }
                if (!ada) System.out.println("Tidak ditemukan");
            }
        } while (pilih != 5);
        System.out.println("Terima kasih!");
    }
}
