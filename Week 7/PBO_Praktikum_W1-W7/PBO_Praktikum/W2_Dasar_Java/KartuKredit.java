import java.util.Scanner;
// Challenge sesi 3: validasi nomor kartu (16 digit, awalan 4/5/6, boleh tanda hubung tiap 4 digit)
public class KartuKredit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Nomor kartu: "); String k = in.nextLine().trim();
        if (!k.matches("\\d{16}|\\d{4}(-\\d{4}){3}")) { System.out.println("Nomor kartu tidak valid! Harus 16 digit (boleh format xxxx-xxxx-xxxx-xxxx)."); return; }
        if (!"456".contains(k.substring(0, 1))) { System.out.println("Nomor kartu tidak valid!\nHarus dimulai dengan 4, 5, atau 6."); return; }
        System.out.println("Nomor kartu valid.");
    }
}
