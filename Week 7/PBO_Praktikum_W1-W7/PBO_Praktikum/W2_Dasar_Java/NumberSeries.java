import java.util.Scanner;
// Sesi 3 Praktek 2: Fibonacci dan cek prima
public class NumberSeries {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Banyak deret Fibonacci: "); int n = in.nextInt();
        long a = 0, b = 1;
        for (int i = 0; i < n; i++) { System.out.print(a + " "); long t = a + b; a = b; b = t; }
        System.out.println();
        System.out.print("Cek prima, masukkan angka: "); int x = in.nextInt();
        boolean prima = x > 1;
        for (int i = 2; i * i <= x; i++) if (x % i == 0) { prima = false; break; }
        System.out.println(x + (prima ? " adalah prima" : " bukan prima"));
    }
}
