import java.util.Scanner;
// Sesi 3 latihan 1: login berlapis, maks 3 percobaan
public class LoginSystem {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("=== Sistem Login ===");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Percobaan " + i + ":");
            System.out.print("Username: "); String u = in.nextLine();
            System.out.print("Password: "); String p = in.nextLine();
            boolean angka = false;
            for (char c : p.toCharArray()) if (Character.isDigit(c)) angka = true;
            if (u.length() < 5 || u.length() > 10) System.out.println("Username harus 5-10 karakter.");
            else if (p.length() < 8 || !angka) System.out.println("Login gagal! Password harus minimal 8 karakter dan mengandung angka.");
            else if (!u.equals("admin") || !p.equals("password123")) System.out.println("Login gagal! Password salah.");
            else { System.out.println("Login berhasil!"); return; }
        }
        System.out.println("Akun terkunci! Terlalu banyak percobaan gagal.");
    }
}
