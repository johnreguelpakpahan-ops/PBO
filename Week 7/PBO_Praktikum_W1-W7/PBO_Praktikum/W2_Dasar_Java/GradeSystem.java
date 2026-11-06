import java.util.Scanner;
// Sesi 3 Praktek 1: nilai mahasiswa -> max, min, rata-rata, huruf
public class GradeSystem {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Jumlah mahasiswa: "); int n = in.nextInt();
        double[] nilai = new double[n];
        for (int i = 0; i < n; i++) {
            do { // ulangi sampai nilai di rentang 0-100
                System.out.print("Nilai " + (i + 1) + ": "); nilai[i] = in.nextDouble();
                if (nilai[i] < 0 || nilai[i] > 100) System.out.println("Harus 0-100!");
            } while (nilai[i] < 0 || nilai[i] > 100);
        }
        double max = nilai[0], min = nilai[0], sum = 0;
        for (double v : nilai) { if (v > max) max = v; if (v < min) min = v; sum += v; }
        for (int i = 0; i < n; i++) {
            String h = nilai[i] >= 85 ? "A" : nilai[i] >= 70 ? "B" : nilai[i] >= 55 ? "C" : nilai[i] >= 40 ? "D" : "E";
            System.out.println("Mhs " + (i + 1) + ": " + nilai[i] + " -> " + h);
        }
        System.out.println("Max=" + max + " Min=" + min + " Rata-rata=" + sum / n);
    }
}
