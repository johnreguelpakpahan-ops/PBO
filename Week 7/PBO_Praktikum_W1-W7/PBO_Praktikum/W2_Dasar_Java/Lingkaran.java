import java.util.Scanner;
// Praktek 3: luas & keliling lingkaran dengan validasi r < 0
public class Lingkaran {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Jari-jari: "); double r = in.nextDouble();
        if (r < 0) { System.out.println("Error: jari-jari tidak boleh negatif!"); return; }
        System.out.printf("Luas    = %.2f%n", Math.PI * r * r);
        System.out.printf("Keliling= %.2f%n", 2 * Math.PI * r);
    }
}
