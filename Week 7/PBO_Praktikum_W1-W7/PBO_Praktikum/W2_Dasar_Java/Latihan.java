import java.util.Scanner;
// Latihan mandiri sesi 2: pilih nomor 1-6 + challenge
public class Latihan {
    static Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("1 Rata-rata | 2 Sisa&Pangkat | 3 Ganjil/Genap | 4 Suhu | 5 Login | 6 Kasir | 7 Palindrome+Vokal");
        System.out.print("Pilih: ");
        int p = Integer.parseInt(in.nextLine().trim());
        switch (p) {
            case 1: rataRata(); break;
            case 2: sisaPangkat(); break;
            case 3: ganjilGenap(); break;
            case 4: suhu(); break;
            case 5: login(); break;
            case 6: kasir(); break;
            case 7: palindrome(); break;
            default: System.out.println("Pilihan tidak ada");
        }
    }
    static void rataRata() {
        double total = 0;
        for (int i = 1; i <= 3; i++) { System.out.print("Nilai " + i + ": "); total += Double.parseDouble(in.nextLine()); }
        System.out.printf("Rata-rata: %.2f%n", total / 3);
    }
    static void sisaPangkat() {
        System.out.print("Angka pertama: "); int a = Integer.parseInt(in.nextLine());
        System.out.print("Angka kedua: "); int b = Integer.parseInt(in.nextLine());
        System.out.println("Sisa bagi: " + (b == 0 ? "tidak bisa" : String.valueOf(a % b)));
        System.out.println("Pangkat: " + (long) Math.pow(a, b));
    }
    static void ganjilGenap() {
        System.out.print("Bilangan: "); int n = Integer.parseInt(in.nextLine());
        System.out.println(n + " adalah bilangan " + (n % 2 == 0 ? "Genap" : "Ganjil"));
    }
    static void suhu() {
        System.out.print("1) C->F  2) F->C : "); String p = in.nextLine();
        System.out.print("Masukkan suhu: "); double t = Double.parseDouble(in.nextLine());
        if (p.equals("1")) System.out.printf("%.1f C = %.1f F%n", t, t * 9 / 5 + 32);
        else System.out.printf("%.1f F = %.2f C%n", t, (t - 32) * 5 / 9);
    }
    static void login() {
        System.out.print("Username: "); String u = in.nextLine();
        System.out.print("Password: "); String p = in.nextLine();
        boolean angka = false;
        for (char c : p.toCharArray()) if (Character.isDigit(c)) angka = true;
        if (u.equals("admin") && p.length() >= 6 && angka) System.out.println("Login berhasil!");
        else System.out.println("Login gagal! Username/password tidak valid.");
    }
    static void kasir() {
        System.out.print("Nama barang: "); String n = in.nextLine();
        System.out.print("Harga: "); double h = Double.parseDouble(in.nextLine());
        System.out.print("Jumlah: "); int j = Integer.parseInt(in.nextLine());
        double total = h * j, diskon = total >= 100000 ? total * 0.1 : 0;
        System.out.println("Barang: " + n);
        System.out.println("Total sebelum diskon: " + (long) total);
        System.out.println("Diskon: " + (long) diskon);
        System.out.println("Total bayar: " + (long) (total - diskon));
    }
    static void palindrome() {
        System.out.print("Kata: "); String k = in.nextLine().toLowerCase();
        String balik = new StringBuilder(k).reverse().toString();
        int vokal = 0;
        for (char c : k.toCharArray()) if ("aiueo".indexOf(c) >= 0) vokal++;
        System.out.println(k.equals(balik) ? "Palindrome" : "Bukan palindrome");
        System.out.println("Jumlah vokal: " + vokal);
    }
}
