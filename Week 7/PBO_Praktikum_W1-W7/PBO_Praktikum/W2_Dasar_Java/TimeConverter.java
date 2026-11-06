import java.util.Scanner;
// Sesi 3 latihan 3: konversi waktu
public class TimeConverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("1. Detik ke HH:MM:SS\n2. HH:MM:SS ke detik");
        System.out.print("Pilihan: "); int p = Integer.parseInt(in.nextLine());
        if (p == 1) {
            System.out.print("Detik: "); int s = Integer.parseInt(in.nextLine());
            System.out.printf("Hasil: %02d:%02d:%02d%n", s / 3600, (s % 3600) / 60, s % 60);
        } else {
            System.out.print("Waktu (HH:MM:SS): "); String[] t = in.nextLine().split(":");
            int total = Integer.parseInt(t[0]) * 3600 + Integer.parseInt(t[1]) * 60 + Integer.parseInt(t[2]);
            System.out.println("Hasil: " + total + " detik");
        }
    }
}
